find -name "*.java" > sources.txt
javac --release 11 @sources.txt
# if compilation fails, exit with error
if [ $? -ne 0 ]; then
    exit 1
fi
java I_testing