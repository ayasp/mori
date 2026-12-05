@echo off
setlocal
cd /d "%~dp0"

echo ========================================
echo  AC Tansu NeoForge Build Start
echo ========================================

call gradlew.bat build
set RESULT=%ERRORLEVEL%

echo.
if %RESULT% equ 0 (
    echo [SUCCESS] Build finished. Check build\libs
) else (
    echo [FAILED] Build failed with error code %RESULT%
)

echo.
pause
endlocal & exit /b %RESULT%
