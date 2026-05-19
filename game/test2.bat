@echo off
dir /s /B *.java > sources.txt
echo Compiling...
javac --release 11 @sources.txt 
if %ERRORLEVEL%==0 (
   java I_testing %1
) else (
   echo Compilation failed
)
@REM java I_testing
