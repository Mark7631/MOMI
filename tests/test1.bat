@echo off
chcp 65001 > nul
setlocal

set "ROOT=%~dp0.."
cd /d "%ROOT%"

(
    echo push^(997^)
    echo read^(pop^(^)^)
    echo write^(pop^(^) + 334^)
    echo abs^(309, 518^)
) > test1.txt

call run.bat --input test1.txt --output out.bin --test

del test1.txt

endlocal