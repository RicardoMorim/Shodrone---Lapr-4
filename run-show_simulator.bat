@echo off
echo Starting show simulator...

REM Get the directory where the script is located
SET SCRIPT_DIR=%~dp0
SET DEPLOY_DIR=%SCRIPT_DIR%deploy\simulator

SET JAR_FILE=
FOR %%F IN ("%DEPLOY_DIR%\*.jar") DO (
  SET JAR_FILE=%%F
  GOTO :found
)

:found
IF "%JAR_FILE%"=="" (
  echo Error: No JAR file found in %DEPLOY_DIR%
  exit /b 1
)

echo Using JAR file: %JAR_FILE%
start java -jar "%JAR_FILE%"
