#!/bin/bash

# ==============================================================================
# Colour setup
# ==============================================================================

info()
{
    printf "[INFO] $@\n"
}

warn()
{
    printf "[WARN] $@\n"
}

error()
{
    printf "[FAIL] $@\n"
}

ok()
{
    printf "[ OK ] $@\n"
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
DIR="$( cd "$( dirname "${BASH_SOURCE}" )" &> /dev/null && pwd )"

# Get folders
USER_HOME=$HOME
EXAM_LOG_DIR="/tmp/exam_audit"
ZIP_OUTPUT="$DIR/exam_bundle.zip"

mkdir -p "$EXAM_LOG_DIR"

# Cleanup old build
rm -f "$ZIP_OUTPUT"

# Define custom sandbox paths relative to $DIR
VSCODE_DATA_DIR="$DIR/vscode-workspace/user-profile/data"
VSCODE_EXTS_DIR="$DIR/vscode-workspace/user-profile/exts"
WORKSPACE_DIR="$DIR/vscode-workspace/code-workspace"
ASSETS_DIR="$DIR/setup-assets"

# Set Codium/Chrome policy content and default tabs
POLICY_CONTENT='{"URLBlocklist": ["*"], "URLAllowlist": ["://cppreference.com", "moodle.univ-ubs.fr", "cas.univ-ubs.fr", "idp.univ-ubs.fr", "ent.univ-ubs.fr"]}'
BROSWER_TABS="https://moodle.univ-ubs.fr https://cppreference.com"

# Set VSCode/Codium restricted settings
SETTINGS_JSON="{\"editor.inlineSuggest.enabled\":false,\"editor.quickSuggestions\":{\"other\":\"inline\",\"comments\":false,\"strings\":false},\"editor.suggestOnTriggerCharacters\":false,\"editor.parameterHints.enabled\":false,\"github.copilot.enable\":{\"*\":false},\"chat.sendElementsToChat.enagled\":false,\"chat.emotyState.history.enabled\":false,\"chat.agent.deniedNetworkDomains\":[\"*\"],\"workbench.settings.enableNaturalLanguageSearch\":false,\"telemetry.telemetryLevel\":\"off\",\"settingsSync.ignoredSettings\":[],\"[c]\":{\"editor.formatOnSave\":true,\"editor.codeActionsOnSave\":{\"source.fixAll\":\"never\"}},\"workbench.startupEditor\":\"none\",\"workbench.activityBar.location\":\"hidden\",\"workbench.statusBar.visible\":true,\"editor.minimap.enabled\":false,\"workbench.browser.enableChatTools\":false,\"terminal.integrated.allowWorkspaceConfiguration\":false,\"terminal.integrated.env.windows\":{\"EXAM_MODE\":\"TRUE\"},\"terminal.integrated.env.osx\":{\"EXAM_MODE\":\"TRUE\"},\"terminal.integrated.env.linux\":{\"EXAM_MODE\":\"TRUE\"},\"workbench.colorTheme\":\"Red\",\"workbench.colorCustomizations\":{\"statusBar.background\":\"#00ff00\",\"statusBar.foreground\":\"#000000\",\"statusBar.noFolderBackground\":\"#b22222\",\"titleBar.inactiveBackground\":\"#005a00\",\"titleBar.inactiveForeground\":\"#ffffff\",\"titleBar.activeBackground\":\"#00ff00\",\"titleBar.activeForeground\":\"#000000\"},\"extensions.allowed\":{\"llvm-vs-code-extensions.vscode-clangd\":true,\"cschlosser.doxdocgen\":true},\"extensions.autoUpdate\":\"off\"}"

# Create environment directories
mkdir -p "$VSCODE_DATA_DIR/User" "$VSCODE_EXTS_DIR" "$WORKSPACE_DIR"


# ==============================================================================
# Browser detection
# ==============================================================================

# (Priority: Chromium -> Google Chrome)
if [ -d "/Applications/Chromium.app" ]; then
    BROWSER_TYPE="Chromium"
    BUNDLE_ID="org.chromium.Chromium"
    BROWSER_CMD="/Applications/Chromium.app/Contents/MacOS/Chromium"
    HIST_PATH="$USER_HOME/Library/Application Support/Chromium/Default/History"
elif [ -d "/Applications/Google Chrome.app" ]; then
    BROWSER_TYPE="Chrome"
    BUNDLE_ID="com.google.Chrome"
    BROWSER_CMD="/Applications/Google Chrome.app/Contents/MacOS/Google Chrome"
    HIST_PATH="$USER_HOME/Library/Application Support/Google/Chrome/Default/History"
else
    error "Neither Chromium nor Google Chrome was detected on this Mac."
    exit 1
fi

# ==============================================================================
# IDE detection
# ==============================================================================

# (Priority: Codium -> VSCode)
if [ -d "/Applications/VSCodium.app" ]; then
    IDE_CMD="/Applications/VSCodium.app/Contents/MacOS/VSCodium"
elif [ -d "/Applications/Visual Studio Code.app" ]; then
    IDE_CMD="/Applications/Visual Studio Code.app/Contents/MacOS/Electron"
else
    error "Neither VSCodium nor VS Code was detected on this Mac."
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
    if [ -e "${VSIX_FILES}" ]; then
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

# Injection via inline sudo
sudo defaults write "$BUNDLE_ID" URLBlocklist -array "*"
sudo defaults write "$BUNDLE_ID" URLAllowlist -array "://cppreference.com" "moodle.univ-ubs.fr" "cas.univ-ubs.fr" "idp.univ-ubs.fr" "ent.univ-ubs.fr"
BROSWER_TABS="https://moodle.univ-ubs.fr https://cppreference.com"

# Create IDE settings file
echo "$SETTINGS_JSON" > "$VSCODE_DATA_DIR/User/settings.json"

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

# Launch sanboxed browser
"$BROWSER_CMD" $BROWSER_TABS --enable-logging --v=1 > /dev/null 2>&1 &

# Launch sandboxed IDE
"$IDE_CMD" --user-data-dir "$VSCODE_DATA_DIR" --extensions-dir "$VSCODE_EXTS_DIR" --verbose "$WORKSPACE_DIR" > /dev/null 2>&1 &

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

echo "Processing submission files..."

# Terminate browser and IDE safely to flush SQLite/History logs to disk
pkill -u "$REAL_USER" -f "$BROWSER_TYPE" 2>/dev/null
pkill -u "$REAL_USER" -f "$(basename "$IDE_CMD")" 2>/dev/null

# Small sleep for VSCode shutdown
sleep 2

# ==============================================================================
# IDE analysis
# ==============================================================================

# Create VSCode forensics folder and recover file history and any settings change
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
sudo defaults read "$BUNDLE_ID" > "$EXAM_LOG_DIR/system_policies_audit/mac_applied_profile.plist" 2>/dev/null

# ==============================================================================
# Clean up and archive generation
# ==============================================================================

# Remove the policy file
sudo defaults delete "$BUNDLE_ID" URLBlocklist 2>/dev/null
sudo defaults delete "$BUNDLE_ID" URLAllowlist 2>/dev/null

# Archive the analysis
cd "$EXAM_LOG_DIR" && zip -r "$ZIP_OUTPUT" . > /dev/null
cd $DIR
rm -rf "$EXAM_LOG_DIR"

# ==============================================================================
# Exam end
# ==============================================================================

ok "System Restored to normal"
echo ""
echo "       --------------------------------------------------------"
echo "       SUCCESS! Your validation archive has been built in the current working directory:"
echo "       --> $ZIP_OUTPUT"
echo "       Please upload this archive alongside your C code files / Makefile"
echo "       --------------------------------------------------------"
