@echo off
chcp 65001 > nul
setlocal

set "ROOT=%~dp0.."
cd /d "%ROOT%"

(
    echo push(12345^)
    echo push(256^)
    echo read^(pop^(^)^)
    echo push^(1024^)
    echo write^(pop^(^) + 17^)
    echo abs^(1024, 2048^)
    echo push^(65535^)
    echo read^(pop^(^)^)
    echo write^(pop^(^) + 100^)
) > test2.txt

call run.bat --input test2.txt --output out.bin --test

del test2.txt

endlocal