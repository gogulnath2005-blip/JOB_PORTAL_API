$ErrorActionPreference = "Stop"

$Version = "3.9.9"
$Base = Join-Path $env:USERPROFILE ".m2\wrapper\dists"
$MavenHome = Join-Path $Base "apache-maven-$Version"
$MavenCmd = Join-Path $MavenHome "bin\mvn.cmd"
$Zip = Join-Path $Base "apache-maven-$Version-bin.zip"

$Url = "https://repo.maven.apache.org/maven2/org/apache/maven/apache-maven/$Version/apache-maven-$Version-bin.zip"

New-Item -ItemType Directory -Force -Path $Base | Out-Null

if (!(Test-Path $MavenCmd)) {
    Write-Host "Downloading Maven $Version..."

    [Net.ServicePointManager]::SecurityProtocol = [Net.SecurityProtocolType]::Tls12

    Invoke-WebRequest -Uri $Url -OutFile $Zip

    Expand-Archive -LiteralPath $Zip -DestinationPath $Base -Force

    Remove-Item $Zip -Force
}

if (!(Test-Path $MavenCmd)) {
    throw "Maven installation failed."
}

& $MavenCmd @args
exit $LASTEXITCODE
