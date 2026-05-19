dir /s /B *.java > sources.txt
javac --release 11 @sources.txt 
if %ERRORLEVEL%==0 (
   java I_prog
) else (
   echo Compilation failed
)
@REM java I_prog
PAUSE
