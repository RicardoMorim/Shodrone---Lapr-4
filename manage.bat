@echo off
if "%~1"=="" goto :help

:process
if /i "%1"=="build" goto :build
if /i "%1"=="run" goto :run
if /i "%1"=="deploy" goto :deploy
if /i "%1"=="clean" goto :clean
if /i "%1"=="help" goto :help
echo Unknown command: %1
goto :help

:build
call ./build-all.bat
goto :end

:run
if "%~2"=="" (
    echo Error: Please specify a component to run
    echo Valid options: backoffice, simulator
    goto :end
)
if /i "%2"=="backoffice" (
    call run-backoffice.bat
    goto :end
)
if /i "%2"=="simulator" (
    call run-show_simulator.bat
    goto :end
)
echo Error: Unknown component: %2
echo Valid options: backoffice, simulator
goto :end


:deploy
if "%~2"=="" (
    echo Error: Please specify a component to deploy
    echo Valid options: backoffice, simulator
    goto :end
)
set COMPONENT=%2
if /i "%COMPONENT%"=="backoffice" (
    set APP_NAME=backoffice
    set MODULE_DIR=backoffice
) else if /i "%COMPONENT%"=="simulator" (
    set APP_NAME=show_simulator
    set MODULE_DIR=show_simulator
) else (
    echo Error: Unknown component: %COMPONENT%
    goto :end
)
:: Find the jar file using a wildcard pattern
set "JAR_FILE="
for /f "delims=" %%F in ('dir /b "%MODULE_DIR%\target\%APP_NAME%-*.jar" 2^>nul') do (
    set "JAR_FILE=%%F"
    goto :foundJar
)
:foundJar
if not defined JAR_FILE (
    echo Error: No jar file matching pattern %APP_NAME%-*.jar found in %MODULE_DIR%\target.
    goto :end
)
echo Found jar: %JAR_FILE%
set DEPLOY_DIR=%~dp0deploy\%APP_NAME%

echo Deploying %APP_NAME%...

:: Stop the app if running 
for /f "tokens=2 delims== " %%i in ('tasklist /fi "imagename eq java.exe" /fo list ^| findstr /i "%JAR_FILE%"') do (
    echo Stopping the application %APP_NAME%...
    taskkill /F /IM java.exe
    timeout /T 5
)

:: Create deploy directory if it does not exist
if not exist "%DEPLOY_DIR%" (
    echo Creating deploy directory: %DEPLOY_DIR%
    mkdir "%DEPLOY_DIR%"
)

:: Also check if the module target folder exists
if not exist "%MODULE_DIR%\target" (
    echo Error: Module target folder "%MODULE_DIR%\target" does not exist.
    goto :end
)

echo Copying %JAR_FILE% to %DEPLOY_DIR%...
copy "%MODULE_DIR%\target\%JAR_FILE%" "%DEPLOY_DIR%"

echo Creating application.properties file...
(
    echo spring.datasource.url=%DATABASE_URL%
    echo spring.datasource.username=%DATABASE_USER%
    echo spring.datasource.password=%DATABASE_PASSWORD%
    echo # Other application settings can be added here
) > "%DEPLOY_DIR%\application.properties"

echo Starting the application %APP_NAME%...
start "" cmd /c "java -jar \"%DEPLOY_DIR%\%JAR_FILE%\" > \"%DEPLOY_DIR%\application.log\" 2>&1"

echo Deployment of %APP_NAME% completed.
goto :end


:clean
mvn clean
goto :end

:help
echo Commands:
echo   build                 Build all modules.
echo   run ^<component^>       Run a component. Valid options:
echo                           backoffice   - Run only the backoffice app.
echo                           simulator    - Run only the show simulator.
echo   deploy ^<component^>    Deploy a component with updated database config.
echo   clean                 Clean build artifacts (runs "mvn clean").
echo   help                  Display this help message.
goto :end

:end