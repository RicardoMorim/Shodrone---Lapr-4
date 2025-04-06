@echo off
if "%~1"=="" goto :help

:process
if /i "%1"=="build" goto :build
if /i "%1"=="run" goto :run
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

:clean
mvn clean
goto :end

:help
echo Commands:
echo   build                 Build all modules.
echo   run ^<component^>       Run a component. Valid options:
echo                            backoffice   - Run only the backoffice app.
echo                            simulator    - Run only the show simulator.
echo   clean                 Clean build artifacts (runs "mvn clean").
echo   help                  Display this help message.
goto :end

:end