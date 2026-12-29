@echo off
setlocal
cd /d "%~dp0"
echo === DIETA FACIL ANDROID 1.0.2 - ADAPTACION WINDOWS 4.0.3 ===
if not defined JAVA_HOME if exist "%ProgramFiles%\Android\Android Studio\jbr\bin\java.exe" set "JAVA_HOME=%ProgramFiles%\Android\Android Studio\jbr"
if not defined ANDROID_HOME if exist "%LOCALAPPDATA%\Android\Sdk\platforms\android-36" set "ANDROID_HOME=%LOCALAPPDATA%\Android\Sdk"
call gradlew.bat --no-daemon :app:assembleDebug
if errorlevel 1 goto error
if not exist SALIDA mkdir SALIDA
copy /y "app\build\outputs\apk\debug\app-debug.apk" "SALIDA\DietaFacil_1_0_2_PANELES_PRUEBAS.apk" >nul
if errorlevel 1 goto error
echo APK creado en SALIDA\DietaFacil_1_0_2_PANELES_PRUEBAS.apk
pause
exit /b 0
:error
echo Error de compilacion. Copia el mensaje anterior.
pause
exit /b 1
