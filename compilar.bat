@echo off
REM Requer JDK 17+ e lib\gson-2.10.1.jar
if not exist out mkdir out
dir /s /b src\*.java > fontes.txt
javac -encoding UTF-8 -cp lib\gson-2.10.1.jar -d out @fontes.txt
del fontes.txt
echo Compilacao concluida.
pause
