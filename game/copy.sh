#!/bin/bash
copy_dir="/tmp/erpegie/copy/"
if [ -d "$copy_dir" ]; then
    rm -r "$copy_dir"
fi

mkdir -p "$copy_dir"

cp I_*.class "$copy_dir"
cp -r assets "$copy_dir"
cp -r dialogi "$copy_dir"
cp -r dzwieki "$copy_dir"
cp -r interfejs "$copy_dir"

zipname="erpegie_$(date +"%Y.%m.%d.%H.%M.%S").zip"
zipdir=$(pwd)"/../zip/"

if [ ! -d "$zipdir" ]; then
    mkdir -p "$zipdir"
fi

pwdd=$(pwd)
cd "$copy_dir"
zip -r -T $zipdir$zipname .
cd "$pwdd"