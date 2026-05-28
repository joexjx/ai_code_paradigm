param(
    [string]$Destination
)

$ErrorActionPreference = "Stop"

$repoRoot = Resolve-Path (Join-Path $PSScriptRoot "..")
$source = Join-Path $repoRoot "skills"

if (-not (Test-Path $source)) {
    throw "Skills source directory not found: $source"
}

if (-not $Destination) {
    if ($env:CODEX_HOME) {
        $Destination = Join-Path $env:CODEX_HOME "skills"
    } else {
        $Destination = Join-Path $HOME ".codex\skills"
    }
}

New-Item -ItemType Directory -Force -Path $Destination | Out-Null

Get-ChildItem -Path $source -Directory | ForEach-Object {
    $target = Join-Path $Destination $_.Name
    if (Test-Path $target) {
        Remove-Item -Recurse -Force -Path $target
    }
    Copy-Item -Recurse -Path $_.FullName -Destination $target
    Write-Host "Installed skill: $($_.Name) -> $target"
}

Write-Host "Done. Restart Codex or refresh skills if the app does not pick them up immediately."
