# Renderiza os arquivos .puml em PNG usando o servidor publico do PlantUML.
# Uso: pwsh ./render-diagrams.ps1

$ErrorActionPreference = 'Stop'

function Get-PlantUmlEncoded([string]$text) {
    $bytes = [System.Text.Encoding]::UTF8.GetBytes($text)
    $ms = New-Object System.IO.MemoryStream
    $deflate = New-Object System.IO.Compression.DeflateStream($ms, [System.IO.Compression.CompressionLevel]::Optimal, $true)
    $deflate.Write($bytes, 0, $bytes.Length)
    $deflate.Dispose()
    $compressed = $ms.ToArray()
    $ms.Dispose()

    $alphabet = '0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz-_'
    $sb = New-Object System.Text.StringBuilder
    for ($i = 0; $i -lt $compressed.Length; $i += 3) {
        $b1 = $compressed[$i]
        $b2 = if ($i + 1 -lt $compressed.Length) { $compressed[$i + 1] } else { 0 }
        $b3 = if ($i + 2 -lt $compressed.Length) { $compressed[$i + 2] } else { 0 }
        [void]$sb.Append($alphabet[$b1 -shr 2])
        [void]$sb.Append($alphabet[(($b1 -band 0x3) -shl 4) -bor ($b2 -shr 4)])
        [void]$sb.Append($alphabet[(($b2 -band 0xF) -shl 2) -bor ($b3 -shr 6)])
        [void]$sb.Append($alphabet[$b3 -band 0x3F])
    }
    return $sb.ToString()
}

$dir = Join-Path $PSScriptRoot 'docs/diagramas'
Get-ChildItem -Path $dir -Filter '*.puml' | ForEach-Object {
    $src = Get-Content $_.FullName -Raw
    $encoded = Get-PlantUmlEncoded $src
    $url = "https://www.plantuml.com/plantuml/png/$encoded"
    $out = Join-Path $dir ($_.BaseName + '.png')
    Write-Host "Renderizando $($_.Name) -> $($_.BaseName).png"
    Invoke-WebRequest -Uri $url -OutFile $out
}
Write-Host 'Concluido.'
