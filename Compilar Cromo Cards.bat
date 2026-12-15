@echo off
setlocal EnableExtensions
set "PROJECT=%~dp0"
set "JAVA_HOME=C:\CartinhaAndroidTools\jdk\jdk-17.0.21.1+2"
set "ANDROID_SDK_ROOT=C:\CartinhaAndroidTools\sdk"
set "ANDROID_HOME=%ANDROID_SDK_ROOT%"
set "GRADLE=C:\CartinhaAndroidTools\gradle\gradle-8.9\bin\gradle.bat"
set "APK=%PROJECT%app\build\outputs\apk\debug\app-debug.apk"

if exist "%PROJECT%app\build" rmdir /s /q "%PROJECT%app\build"
call "%GRADLE%" --project-dir "%PROJECT%" --no-daemon clean assembleDebug
if errorlevel 1 (
  echo Build falhou.
  pause
  exit /b 1
)
if not exist "%APK%" (
  echo APK nao foi gerado.
  pause
  exit /b 1
)
echo Build concluida: %APK%
pause
