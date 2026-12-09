#!/bin/bash
mkdir -p out
javac -encoding UTF-8 -cp lib/gson-2.10.1.jar -d out $(find src -name "*.java")
echo "Compilacao concluida."
