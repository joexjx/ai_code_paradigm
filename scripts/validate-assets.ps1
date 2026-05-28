$ErrorActionPreference = "Stop"

$repoRoot = Resolve-Path (Join-Path $PSScriptRoot "..")
$validator = "C:\Users\DELL\.codex\skills\.system\skill-creator\scripts\quick_validate.py"

if (-not (Test-Path $validator)) {
    throw "Codex skill validator not found: $validator"
}

Write-Host "Validating Codex Skills..."
Get-ChildItem -Path (Join-Path $repoRoot "skills") -Directory | ForEach-Object {
    python $validator $_.FullName
}

Write-Host "Checking required template files..."
$required = @(
    "docs\methodology.md",
    "docs\development-standard.md",
    "docs\collaboration-process.md",
    "docs\testing-ops-standard.md",
    "templates\project-docs\requirements.md",
    "templates\agent-workspace\TEAM.md",
    "templates\java-spring-api\server\pom.xml",
    "templates\python-fastapi\pyproject.toml",
    "templates\frontend-shadcn\README.md",
    "claude\CLAUDE.md"
)

foreach ($path in $required) {
    $full = Join-Path $repoRoot $path
    if (-not (Test-Path $full)) {
        throw "Missing required file: $path"
    }
}

Write-Host "Checking Markdown links..."
$markdownFiles = Get-ChildItem -Path $repoRoot -Recurse -Filter "*.md" | Where-Object {
    $_.FullName -notmatch "\\.git\\" -and
    $_.FullName -notmatch "\\node_modules\\" -and
    $_.FullName -notmatch "\\target\\" -and
    $_.FullName -notmatch "\\dist\\"
}

foreach ($file in $markdownFiles) {
    $content = Get-Content -Raw -Encoding UTF8 $file.FullName
    $matches = [regex]::Matches($content, "\[[^\]]+\]\(([^)]+)\)")
    foreach ($match in $matches) {
        $target = $match.Groups[1].Value
        if ($target -match "^(https?|mailto):" -or $target.StartsWith("#")) {
            continue
        }
        $targetPath = $target.Split("#")[0]
        if (-not $targetPath) {
            continue
        }
        $resolved = Join-Path $file.DirectoryName $targetPath
        if (-not (Test-Path $resolved)) {
            throw "Broken Markdown link in $($file.FullName): $target"
        }
    }
}

Write-Host "All asset checks passed."
