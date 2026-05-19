#!/bin/bash

rootDir=$(dirname "$0")
fileCount=0
lineCount=0
echo ""
find "$rootDir" -name "*.java" | while read -r file; do
    ((fileCount++))
    lineCount=$(($(cat "$file" | wc -l) + lineCount))
    # Move the cursor to the beginning of the line and clear the line
    # echo -e "\033[1A\033[0K"
    # Print the new information
    echo -e "\033[1A\033[0KTotal lines: $lineCount, Total .java files: $fileCount"
done
