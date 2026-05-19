sources=$(find . -name "*.java")
echo "Compiling..."
javac --release 11 $sources
if [ $? -eq 0 ]; then
   java I_prog
else
   echo "Compilation failed"
fi
# java I_prog
read -p "Press Enter to continue..."
