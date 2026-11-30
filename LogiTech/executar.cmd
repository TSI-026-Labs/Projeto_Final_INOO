@echo off
rem Compila o src e roda a Main do LogiTech (configurado no T21).
rem Uso: executar.cmd               (entrada pelo teclado; Ctrl+Z e Enter encerram)
rem      executar.cmd entrada.txt   (entrada redirecionada do arquivo)
rem O botao Run Code (Code Runner) do VS Code chama este script (.vscode/settings.json).
rem -sourcepath compila a Main e todas as classes que ela usa, a partir do src.
rem O caminho da entrada vira absoluto antes do cd, para valer a partir da pasta de onde o script foi chamado.

set "ENTRADA=%~f1"
cd /d "%~dp0"
javac -encoding UTF-8 -sourcepath src -d out src\br\edu\ifsp\logitech\Main.java
if errorlevel 1 exit /b 1

if "%ENTRADA%"=="" (
    java -cp out br.edu.ifsp.logitech.Main
) else (
    java -cp out br.edu.ifsp.logitech.Main < "%ENTRADA%"
)
