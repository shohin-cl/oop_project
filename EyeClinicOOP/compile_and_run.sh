#!/bin/bash
# Компиляция и запуск Eye Clinic AI
echo "=== Компиляция Eye Clinic AI ==="
mkdir -p out
find src -name "*.java" > sources.txt
javac -d out @sources.txt
if [ $? -eq 0 ]; then
    echo "=== Запуск ==="
    java -cp out Main
else
    echo "Ошибка компиляции"
fi
