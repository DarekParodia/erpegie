#!/bin/bash

# Directory path
logs_dir="logs/errors"

# Get the latest file
latest_file=$(ls -t "$logs_dir" | head -n1)

# Open the latest file in a text editor
xdg-open "$logs_dir/$latest_file"