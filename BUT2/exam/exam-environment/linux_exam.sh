#!/bin/bash

# ==============================================================================
# Colour setup
# ==============================================================================

LIGHT_RED='\033[01;31m'
LIGHT_YELLOW='\033[01;33m'
LIGHT_GREEN='\033[01;32m'
RESET='\033[00m'

info()
{
    printf "[${WHITE}INFO${RESET}] $@\n"
}

warn()
{
    printf "[${LIGHT_YELLOW}WARN${RESET}] $@\n"
}

error()
{
    printf "[${LIGHT_RED}FAIL${RESET}] $@\n"
}

ok()
{
    printf "[ ${LIGHT_GREEN}OK${RESET} ] $@\n"
}

empty()
{
    printf "[ .. ] $@\n"
}

echo "       --------------------------------------------------------"
echo "       Exam Environment Starting-Up..."
echo "       --------------------------------------------------------"
echo ""

# ==============================================================================
# Script start with Sudo check
# ==============================================================================

if [ $(id -u) -eq 0 ]; then
    error "The script must be run as a local user"
    info "Inline sudo will be called when needed"
    exit 1
fi

warn "Certain parts of this script need sudo"
warn "Please check sudo permissions now"

if ! sudo whoami 2>&1 &>/dev/null; then
    error "Sudo failure"
    error "Please try again"
    exit 1
fi

ok "Sudo check passed"

# ==============================================================================
# Setup initial variables
# ==============================================================================

# Get the absolute path containing the current script
DIR="$( cd "$( dirname "${BASH_SOURCE[0]}" )" &> /dev/null && pwd )"

# Get folders
USER_HOME=$(eval echo ~$USER)
EXAM_LOG_DIR="/tmp/exam_audit"
ZIP_OUTPUT="$DIR/exam_bundle.zip"
mkdir -p "$EXAM_LOG_DIR"

# Cleanup old build
rm -f "$ZIP_OUTPUT"

# Define custom sandbox paths relative to $DIR
VSCODE_DATA_DIR="$DIR/restricted-vscode/user-profile/data"
VSCODE_EXTS_DIR="$DIR/restricted-vscode/user-profile/exts"
WORKSPACE_DIR="$DIR/exam-workspace"
ASSETS_DIR="$DIR/setup-assets"

# Set Codium/Chrome policy content and default tabs
POLICY_CONTENT='{"URLBlocklist": ["*"], "URLAllowlist": ["://cppreference.com", "moodle.univ-ubs.fr", "cas.univ-ubs.fr", "idp.univ-ubs.fr", "ent.univ-ubs.fr"]}'
BROSWER_TABS="https://moodle.univ-ubs.fr https://cppreference.com"

# Set VSCode/Codium restricted settings
SETTINGS_JSON="{\"editor.inlineSuggest.enabled\":false,\"editor.quickSuggestions\":{\"other\":\"inline\",\"comments\":false,\"strings\":false},\"editor.suggestOnTriggerCharacters\":false,\"editor.parameterHints.enabled\":false,\"github.copilot.enable\":{\"*\":false},\"chat.sendElementsToChat.enagled\":false,\"chat.emotyState.history.enabled\":false,\"chat.agent.deniedNetworkDomains\":[\"*\"],\"workbench.settings.enableNaturalLanguageSearch\":false,\"telemetry.telemetryLevel\":\"off\",\"settingsSync.ignoredSettings\":[],\"[c]\":{\"editor.formatOnSave\":true,\"editor.codeActionsOnSave\":{\"source.fixAll\":\"never\"}},\"workbench.startupEditor\":\"none\",\"workbench.activityBar.location\":\"hidden\",\"workbench.statusBar.visible\":true,\"editor.minimap.enabled\":false,\"workbench.browser.enableChatTools\":false,\"terminal.integrated.allowWorkspaceConfiguration\":false,\"terminal.integrated.env.windows\":{\"EXAM_MODE\":\"TRUE\"},\"terminal.integrated.env.osx\":{\"EXAM_MODE\":\"TRUE\"},\"terminal.integrated.env.linux\":{\"EXAM_MODE\":\"TRUE\"},\"workbench.colorTheme\":\"Red\",\"workbench.colorCustomizations\":{\"statusBar.background\":\"#00ff00\",\"statusBar.foreground\":\"#000000\",\"statusBar.noFolderBackground\":\"#b22222\",\"titleBar.inactiveBackground\":\"#005a00\",\"titleBar.inactiveForeground\":\"#ffffff\",\"titleBar.activeBackground\":\"#00ff00\",\"titleBar.activeForeground\":\"#000000\"},\"extensions.allowed\":{\"llvm-vs-code-extensions.vscode-clangd\":true,\"cschlosser.doxdocgen\":true},\"extensions.autoUpdate\":\"off\"}"

# Create environment directories
mkdir -p "$VSCODE_DATA_DIR" "$VSCODE_EXTS_DIR" "$WORKSPACE_DIR"

# ==============================================================================
# Browser detection
# ==============================================================================

# (Priority: Chromium -> Google Chrome)
if command -v chromium &>/dev/null || command -v chromium-browser &>/dev/null; then
    BROWSER_TYPE="Chromium"
    if command -v chromium &>/dev/null; then BROWSER_CMD="chromium"; else BROWSER_CMD="chromium-browser"; fi
    if [[ $(command -v $BROWSER_CMD) == *"/snap/"* ]]; then
        POLICY_DIR="/var/snap/chromium/current/policies/managed"
        HIST_PATH="$USER_HOME/snap/chromium/current/.config/chromium/Default/History"
    else
        POLICY_DIR="/etc/chromium/policies/managed"
        HIST_PATH="$USER_HOME/.config/chromium/Default/History"
    fi
elif command -v google-chrome &>/dev/null || command -v google-chrome-stable &>/dev/null; then
    BROWSER_TYPE="Chrome"
    if command -v google-chrome &>/dev/null; then BROWSER_CMD="google-chrome"; else BROWSER_CMD="google-chrome-stable"; fi
    POLICY_DIR="/etc/opt/chrome/policies/managed"
    HIST_PATH="$USER_HOME/.config/google-chrome/Default/History"
else
    fail "Neither Chromium nor Google Chrome was detected"
    rm -rf "$EXAM_LOG_DIR"
    exit 1
fi

# ==============================================================================
# IDE detection
# ==============================================================================

# (Priority: Codium -> VSCode)
if command -v codium &>/dev/null; then
    IDE_CMD="codium"
elif command -v code &>/dev/null; then
    IDE_CMD="code"
else
    fail "Neither VSCodium ('codium') nor VS Code ('code') was detected"
    rm -rf "$EXAM_LOG_DIR"
    exit 1
fi

ok "Browser -> $BROWSER_TYPE"
ok "IDE -> $IDE_CMD"

# ==============================================================================
# Install provided extensions
# ==============================================================================
# Scans the setup-assets directory for downloaded .vsix containers and
# forces local silent installation blocks into sandboxed extensions tree.
if [ -d "$ASSETS_DIR" ]; then
    VSIX_FILES=("$ASSETS_DIR"/*.vsix)
    if [ -e "${VSIX_FILES[0]}" ]; then
        info "Provisioning offline course extensions..."
        for vsix in "$ASSETS_DIR"/*.vsix; do
            empty " -> Extracting: $(basename "$vsix")"
            "$IDE_CMD" --extensions-dir "$VSCODE_EXTS_DIR" --install-extension "$vsix" --force >/dev/null 2>&1
        done
    fi
fi

echo ""
echo "       --------------------------------------------------------"
echo ""
warn "Elevated privileges are required to apply network policies"

# ==============================================================================
# Configure browser policy and IDE settings
# ==============================================================================

# Create browser policy file
sudo mkdir -p "$POLICY_DIR"
POLICY_FILE="$POLICY_DIR/exam_policy.json"
echo "$POLICY_CONTENT" | sudo tee "$POLICY_FILE" 1> /dev/null

# Create IDE settings file
echo "$SETTINGS_JSON" > "${VSCODE_DATA_DIR}/User/settings.json"

# ==============================================================================
# Initialise forensic logging
# ==============================================================================

# Create browser forensics folder
mkdir -p "$EXAM_LOG_DIR/browser_forensics"

export CHROME_LOG_FILE="$EXAM_LOG_DIR/browser_forensics/browser_network.log"

# ==============================================================================
# Start browser and IDE
# ==============================================================================

ok "EXAM LOCKDOWN ACTIVATED"

# Launch sandboxed browser
empty "Spawning isolated $BROWSER_TYPE..."
"$BROWSER_CMD" $BROSWER_TABS --enable-logging --v=1 > /dev/null 2>&1 &
BROWSER_PID=$!

# Launch sandboxed IDE
empty "Spawning isolated $IDE_CMD Environment..."
"$IDE_CMD" \
    --user-data-dir "$VSCODE_DATA_DIR" \
    --extensions-dir "$VSCODE_EXTS_DIR" \
    --verbose \
    "$WORKSPACE_DIR" > /dev/null 2>&1 &

# Give time for them to awaken
sleep 2

# ==============================================================================
# Wait for shutdown ...
# ==============================================================================

echo ""
echo "       --------------------------------------------------------"
echo "       Applications are running. Do NOT close this terminal window"
echo "       --------------------------------------------------------"
read -p "       Press [ENTER] only when your exam is completely finished to generate submission files..."
echo ""

# ==============================================================================
# Forensic harvesting
# ==============================================================================

info "Processing submission files..."

# Terminate browser and IDE safely to flush SQLite/History logs to disk
pkill -f "$BROWSER_CMD" 2>/dev/null
pkill -f "$IDE_CMD" 2>/dev/null

# Small sleep for VSCode shutdown
sleep 2

# ==============================================================================
# IDE analysis
# ==============================================================================

# Create VSCode forensice folder and recover file history and any settings change
mkdir -p "$EXAM_LOG_DIR/vscode_forensics"

if [ -d "$VSCODE_DATA_DIR/User/History" ]; then
    cp -r "$VSCODE_DATA_DIR/User/History" "$EXAM_LOG_DIR/vscode_forensics/file_save_history"
fi

if [ -f "$VSCODE_DATA_DIR/User/settings.json" ]; then
    cp "$VSCODE_DATA_DIR/User/settings.json" "$EXAM_LOG_DIR/vscode_forensics/applied_settings.json"
fi

if [ -f "$WORKSPACE_DIR/.vscode/settings.json" ]; then
    cp "$WORKSPACE_DIR/.vscode/settings.json" "$EXAM_LOG_DIR/vscode_forensics/workspace_override_settings.json"
fi

# Capture the most recent system runtime logs folder
LATEST_LOGS_DIR=$(ls -td "$VSCODE_DATA_DIR/logs/"*/ 2>/dev/null | head -1)
if [ -d "$LATEST_LOGS_DIR" ]; then
    cp -r "$LATEST_LOGS_DIR" "$EXAM_LOG_DIR/vscode_forensics/runtime_logs"
fi

# ==============================================================================
# Browser analysis
# ==============================================================================

# Recover browser history
if [ -f "$HIST_PATH" ]; then
    cp "$HIST_PATH" "$EXAM_LOG_DIR/browser_forensics/browser_history.db"
fi

# Recover copies of ALL policy files on device
[ -d "/etc/chromium/policies" ] && cp -r "/etc/chromium/policies" "$EXAM_LOG_DIR/browser_forensics/etc_chromium" 2>/dev/null
[ -d "/var/snap/chromium/current/policies" ] && cp -r "/var/snap/chromium/current/policies" "$EXAM_LOG_DIR/browser_forensics/snap_chromium" 2>/dev/null
[ -d "/etc/opt/chrome/policies" ] && cp -r "/etc/opt/chrome/policies" "$EXAM_LOG_DIR/browser_forensics/etc_chrome" 2>/dev/null

# ==============================================================================
# Clean up and archive generation
# ==============================================================================

# Remove the policy file
sudo rm -f "$POLICY_FILE"

# Archive the analysis
if command -v zip &>/dev/null; then
    cd "$EXAM_LOG_DIR" && zip -r "$ZIP_OUTPUT" . > /dev/null
else
    ZIP_OUTPUT="$DIR/exam_bundle.tar.gz"
    cd "$EXAM_LOG_DIR" && tar -czf "$ZIP_OUTPUT" .
fi
cd $DIR

# Remove log analysis
rm -rf "$EXAM_LOG_DIR"

# ==============================================================================
# Exam end
# ==============================================================================

ok "System Restored to normal"
echo ""
echo "       --------------------------------------------------------"
printf "       ${LIGHT_GREEN}SUCCESS${RESET}! Your validation archive has been built in the current working directory:\n"
echo "       --> $ZIP_OUTPUT"
echo "       Please upload this archive alongside your C code files / Makefile"
echo "       --------------------------------------------------------"
