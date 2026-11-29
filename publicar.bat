@echo off
setlocal
cd /d "%~dp0"

rem Le a versao atual do pom.xml
for /f "usebackq delims=" %%v in (`powershell -NoProfile -Command "([xml](Get-Content pom.xml)).project.version"`) do set "CUR=%%v"

echo ==========================================
echo  ChatManager - Publicar atualizacao
echo  Versao atual: %CUR%
echo ==========================================
echo.
set "VER="
set "MSG="
set /p "VER=Nova versao (ex: 1.1) - ENTER para so enviar sem release: "
set /p "MSG=Mensagem do commit: "
if "%MSG%"=="" set "MSG=Atualizacao"

if "%VER%"=="" goto commit

rem Impede versao repetida
git rev-parse -q --verify "refs/tags/v%VER%" >nul && (
    echo [ERRO] A tag v%VER% ja existe. Escolha outra versao.
    goto fim
)

rem Atualiza a versao no pom.xml (primeira tag <version> = versao do projeto)
powershell -NoProfile -Command "$p='pom.xml'; $c=[IO.File]::ReadAllText($p); $c=([regex]'<version>[^<]*</version>').Replace($c,'<version>%VER%</version>',1); [IO.File]::WriteAllText($p,$c)"
if errorlevel 1 goto erro

:commit
git add -A
git diff --cached --quiet && (
    echo Nada novo para commitar.
) || (
    git commit -m "%MSG%"
    if errorlevel 1 goto erro
)

echo Enviando para o GitHub...
git push origin main
if errorlevel 1 goto erro

if "%VER%"=="" goto ok

git tag -a "v%VER%" -m "Versao %VER%"
if errorlevel 1 goto erro
git push origin "v%VER%"
if errorlevel 1 goto erro

echo.
echo Release v%VER% sera criada pelo GitHub Actions em ~1 minuto:
echo https://github.com/guilhermeteixeira01/ChatManager-MC/releases
goto fim

:ok
echo.
echo Enviado. Build rodando em:
echo https://github.com/guilhermeteixeira01/ChatManager-MC/actions
goto fim

:erro
echo.
echo [ERRO] Algo falhou. Veja a mensagem acima.

:fim
echo.
pause
