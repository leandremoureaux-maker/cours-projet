# ==============================================================================
# Colour setup
# ==============================================================================

function info
{
    param (
        [string]$msg
    )

    Write-Host "[" -NoNewline
    Write-Host "INFO" -NoNewline -ForegroundColor White
    Write-Host "] $msg"
}

function warn
{
    param (
        [string]$msg
    )

    Write-Host "[" -NoNewline
    Write-Host "WARN" -NoNewline -ForegroundColor Yellow
    Write-Host "] $msg"
}

function fail
{
    param (
        [string]$msg
    )

    Write-Host "[" -NoNewline
    Write-Host "FAIL" -NoNewline -ForegroundColor Red
    Write-Host "] $msg"
}

function ok
{
    param (
        [string]$msg
    )

    Write-Host "[ " -NoNewline
    Write-Host "OK" -NoNewline -ForegroundColor Green
    Write-Host " ] $msg"
}

function empty
{
    param (
        [string]$msg
    )

    Write-Host "[ .. ] $msg"
}

Write-Host "       --------------------------------------------------------"
Write-Host "       Exam Environment Starting-Up..."
Write-Host "       --------------------------------------------------------"
Write-Host ""

# ==============================================================================
# Setup initial variables
# ==============================================================================

# Get the absolute path containing the current script
$ScriptDir = Split-Path -Path $MyInvocation.MyCommand.Definition -Parent $UserHome = $env:USERPROFILE

# Get folders
$LogDir = "C:\temp\exam_audit"
$ZipOutput = "$ScriptDir\exam_bundle.zip"

# Create new log folder and cleanup old build
If (!(Test-Path $LogDir)) { New-Item -ItemType Directory -Path $LogDir | Out-Null }
If (Test-Path $ZipOutput) { Remove-Item $ZipOutput -Force }

# Define custom sandbox paths relative to $ScriptDir
$VscodeDataDir = "$ScriptDir\vscode-workspace\user-profile\data"
$VscodeExtsDir = "$ScriptDir\vscode-workspace\user-profile\exts"
$WorkspaceDir  = "$ScriptDir\vscode-workspace\code-workspace"
$AssetsDir     = "$ScriptDir\setup-assets"

# Set VSCode/Codium restricted settings
$SettingsJson = '{"editor.inlineSuggest.enabled":false,"editor.quickSuggestions":{"other":"inline","comments":false,"strings":false},"editor.suggestOnTriggerCharacters":false,"editor.parameterHints.enabled":false,"github.copilot.enable":{"*":false},"chat.sendElementsToChat.enagled":false,"chat.emotyState.history.enabled":false,"chat.agent.deniedNetworkDomains":["*"],"workbench.settings.enableNaturalLanguageSearch":false,"telemetry.telemetryLevel":"off","settingsSync.ignoredSettings":[],"[c]":{"editor.formatOnSave":true,"editor.codeActionsOnSave":{"source.fixAll":"never"}},"workbench.startupEditor":"none","workbench.activityBar.location":"hidden","workbench.statusBar.visible":true,"editor.minimap.enabled":false,"workbench.browser.enableChatTools":false,"terminal.integrated.allowWorkspaceConfiguration":false,"terminal.integrated.env.windows":{"EXAM_MODE":"TRUE"},"terminal.integrated.env.osx":{"EXAM_MODE":"TRUE"},"terminal.integrated.env.linux":{"EXAM_MODE":"TRUE"},"workbench.colorTheme":"Red","workbench.colorCustomizations":{"statusBar.background":"#00ff00","statusBar.foreground":"#000000","statusBar.noFolderBackground":"#b22222","titleBar.inactiveBackground":"#005a00","titleBar.inactiveForeground":"#ffffff","titleBar.activeBackground":"#00ff00","titleBar.activeForeground":"#000000"},"extensions.allowed":{"llvm-vs-code-extensions.vscode-clangd":true,"cschlosser.doxdocgen":true},"extensions.autoUpdate":"off"}'

# Create environment directories
New-Item -ItemType Directory -Path "$VscodeDataDir\User" -Force | Out-Null
New-Item -ItemType Directory -Path $VscodeExtsDir -Force | Out-Null
New-Item -ItemType Directory -Path $WorkspaceDir -Force | Out-Null

# ==============================================================================
# Browser detection
# ==============================================================================

# (Priority: Chromium -> Google Chrome)
$ChromiumPaths = @("$env:ProgramFiles\Chromium\Application\chrome.exe", "${env:ProgramFiles(x86)}\Chromium\Application\chrome.exe", "$UserHome\AppData\Local\Chromium\Application\chrome.exe")
$ChromePaths   = @("$env:ProgramFiles\Google\Chrome\Application\chrome.exe", "${env:ProgramFiles(x86)}\Google\Chrome\Application\chrome.exe", "$UserHome\AppData\Local\Google\Chrome\User Data\Default\History")

$BrowserPath = $null; $RegPath = $null; $HistPath = $null

foreach ($Path in $ChromiumPaths) { if (Test-Path $Path) {$BrowserPath = $Path; $RegPath = "HKLM:\SOFTWARE\Policies\Chromium"; $HistPath = "$UserHome\AppData\Local\Chromium\User Data\Default\History"; break } }
if ($BrowserPath -eq $null) { foreach ($Path in $ChromePaths) { if (Test-Path $Path) {$BrowserPath = $Path; $RegPath = "HKLM:\SOFTWARE\Policies\Google\Chrome"; $HistPath = "$UserHome\AppData\Local\Google\Chrome\User Data\Default\History"; break } } }

if ($BrowserPath -eq $null) { fail "Neither Chromium nor Google Chrome was located."; return }

# ==============================================================================
# IDE detection
# ==============================================================================

# (Priority: Codium -> VSCode)
$IdePaths = @("$UserHome\AppData\Local\Programs\VSCodium\VSCodium.exe", "$env:ProgramFiles\VSCodium\VSCodium.exe", "$UserHome\AppData\Local\Programs\Microsoft VS Code\Code.exe", "$env:ProgramFiles\Microsoft VS Code\Code.exe")
$IdePath = $null
foreach ($Path in $IdePaths) { if (Test-Path $Path) { $IdePath = $Path; break } }

if ($IdePath -eq $null) {fail "Neither VSCodium nor VS Code was located."; return }

ok "Browser -> $BrowserPath"
ok "IDE -> $IdePath"

# ==============================================================================
# Install provided extensions
# ==============================================================================
# Scans the setup-assets directory for downloaded .vsix containers and
# forces local silent installation blocks into sandboxed extensions tree.
if (Test-Path $AssetsDir) {
    $VsixFiles = Get-ChildItem -PathAssetsDir -Filter *.vsix
    if ($VsixFiles) {
        info "Provisioning offline course extensions..."
        foreach ($vsix in $VsixFiles) {
            empty " -> Extracting: $(vsix.Name)"
            & $IdePath --extensions-dir "$VscodeExtsDir" --install-extension "$(vsix.FullName)" --force | Out-Null
        }
    }
}

Write-Host ""
Write-Host "       --------------------------------------------------------"
Write-Host ""
warn "Elevated privileges are required to apply network policies"

# ==============================================================================
# Configure browser policy and IDE settings
# ==============================================================================

# Set Codium/Chrome policy content and default tabs
$RegScript = "New-Item -Path '$RegPath\URLBlocklist' -Force; New-Item -Path '$RegPath\URLAllowlist' -Force; Set-ItemProperty -Path '$RegPath\URLBlocklist' -Name '1' -Value '*'; Set-ItemProperty -Path '$RegPath\URLAllowlist' -Name '1' -Value '://cppreference.com'; Set-ItemProperty -Path '$RegPath\URLAllowlist' -Name '2' -Value 'moodle.univ-ubs.fr'; Set-ItemProperty -Path '$RegPath\URLAllowlist' -Name '3' -Value 'cas.univ-ubs.fr'; Set-ItemProperty -Path '$RegPath\URLAllowlist' -Name '4' -Value 'idp.univ-ubs.fr'; Set-ItemProperty -Path '$RegPath\URLAllowlist' -Name '5' -Value 'ent.univ-ubs.fr'"

Start-Process powershell -ArgumentList "-NoProfile -ExecutionPolicy Bypass -Command $RegScript" -Verb RunAs -WindowStyle Hidden -Wait

$BROSWER_TABS = "https://moodle.univ-ubs.fr https://cppreference.com"

# Overwrite settings profile instantly right before execution triggers
$SettingsJson | Out-File -FilePath "$VscodeDataDir\User\settings.json" -Encoding utf8 -Force

# ==============================================================================
# Initialise forensic logging
# ==============================================================================

# Create browser forensics folder
If (!(Test-Path "$LogDir\browser_forensics")) { New-Item -ItemType Directory -Path "$LogDir\browser_forensics" | Out-Null }

$env:CHROME_LOG_FILE = "$LogDir8\browser_forensics\browser_network.log"

# ==============================================================================
# Start browser and IDE
# ==============================================================================

ok "EXAM LOCKDOWN ACTIVATED"

# Launch sandboxed browser
empty "Spawning isolated $BROWSER_TYPE..."
Start-Process -FilePath $BrowserPath -ArgumentList $BROWSER_TABS, "--enable-logging", "--v=1"

# Launch sandboxed IDE
empty "Spawning isolated $IDE_CMD Environment..."
Start-Process -FilePath $IdePath -ArgumentList "--user-data-dir `"$VscodeDataDir`"", "--extensions-dir `"$VscodeExtsDir`"", "--verbose", "`"$WorkspaceDir`""

# Give time for them to awaken
Start-Sleep -Seconds 2

# ==============================================================================
# Wait for shutdown ...
# ==============================================================================

Write-Host ""
Write-Host "       --------------------------------------------------------"
Write-Host "       Applications are running. Do NOT close this terminal window"
Write-Host "       --------------------------------------------------------"
Read-Host "       Press [ENTER] only when your exam is completely finished to generate submission files..."
Write-Host ""

# ==============================================================================
# Forensic harvesting
# ==============================================================================

info "Processing submission files..."

# Terminate browser and IDE safely to flush SQLite/History logs to disk
Stop-Process -Name (Split-Path $BrowserPath -Leaf).Replace(".exe","") -Force -ErrorAction SilentlyContinue
Stop-Process -Name (Split-Path $IdePath -Leaf).Replace(".exe","") -Force -ErrorAction SilentlyContinue

# Small sleep for VSCode shutdown
Start-Sleep -Seconds 2

# ==============================================================================
# IDE analysis
# ==============================================================================

# Create VSCode forensice folder and recover file history and any settings change
New-Item -ItemType Directory -Path "$LogDir\vscode_forensics" | Out-Null

if (Test-Path "$VscodeDataDir\User\History") { Copy-Item -Path "$VscodeDataDir\User\History" -Destination "$LogDir\vscode_forensics\file_save_history" -Recurse -Force }
if (Test-Path "$VscodeDataDir\User\settings.json") { Copy-Item -Path "$VscodeDataDir\User\settings.json" -Destination "$LogDir\vscode_forensics\applied_settings.json" -Force }
if (Test-Path "$WorkspaceDir\.vscode\settings.json") { Copy-Item -Path "$WorkspaceDir\.vscode\settings.json" -Destination "$LogDir\vscode_forensics\workspace_override_settings.json" -Force }

# Capture the most recent system runtime logs folder
$LatestLogs = Get-ChildItem -Path "$VscodeDataDir\logs" | Sort-Object LastWriteTime -Descending | Select-Object -First 1
if ($LatestLogs) { Copy-Item -Path $LatestLogs.FullName -Destination "$LogDir\vscode_forensics\runtime_logs" -Recurse -Force }

# ==============================================================================
# Browser analysis
# ==============================================================================

# Recover browser history
if (Test-Path $HistPath) { Copy-Item -Path $HistPath -Destination "$LogDir\browser_history.db" -Force }

# Dump registry configurations right before tearing them out to check for bypasses
Start-Process powershell -ArgumentList "-NoProfile -Command reg export '$RegPath' '$LogDir\system_policies_audit\windows_applied_registry.reg' /y" -Verb RunAs -WindowStyle Hidden -Wait

# ==============================================================================
# Clean up and archive generation
# ==============================================================================

# Remove the policy settings
$CleanScript = "Remove-Item -Path '$RegPath' -Recurse -Force"
Start-Process powershell -ArgumentList "-NoProfile -Command $CleanScript" -Verb RunAs -WindowStyle Hidden -Wait

# Archive the analysis
Add-Type -AssemblyName System.IO.Compression.FileSystem
[System.IO.Compression.ZipFile]::CreateFromDirectory($LogDir,$ZipOutput)

# Remove log analysis
Remove-Item $LogDir -Recurse -Force

# ==============================================================================
# Exam end
# ==============================================================================

ok "System Restored to normal"
Write-Host ""
Write-Host "       --------------------------------------------------------"
Write-Host "       " -NoNewline
Write-Host "SUCCESS" -NoNewline -ForegroundColor Green
Write-Host "! Your validation archive has been built in the current working directory:"
Write-Host "       --> $ZipOutput"
Write-Host "       Please upload this archive alongside your C code files / Makefile"
Write-Host "       --------------------------------------------------------"
