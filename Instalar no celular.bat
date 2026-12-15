@echo off
setlocal
set "APK=%~dp0app\build\outputs\apk\debug\app-debug.apk"
if not exist "%APK%" (
  echo APK nao encontrado. Execute primeiro Compilar Cromo Cards.bat
  pause
  exit /b 1
)
C:\CartinhaAndroidTools\sdk\platform-tools\adb.exe install -r "%APK%"
if errorlevel 1 pause
