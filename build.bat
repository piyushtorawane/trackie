@echo off
echo Creating data directory...
mkdir data >nul 2>&1

echo Downloading SQLite JDBC driver...
powershell -Command "If (!(Test-Path 'lib')) { New-Item -ItemType Directory -Name 'lib' }"
powershell -Command "If (!(Test-Path 'lib/sqlite-jdbc-3.36.0.3.jar')) { Invoke-WebRequest -Uri 'https://repo1.maven.org/maven2/org/xerial/sqlite-jdbc/3.36.0.3/sqlite-jdbc-3.36.0.3.jar' -OutFile 'lib/sqlite-jdbc-3.36.0.3.jar' }"

echo Compiling Java files...
javac -cp "lib/*;src/main/java" src/main/java/db/DatabaseHelper.java src/main/java/model/Transaction.java src/main/java/model/Category.java src/main/java/model/Budget.java src/main/java/ui/DashboardPanel.java src/main/java/ui/TransactionFormPanel.java src/main/java/ui/MainWindow.java

if %errorlevel% == 0 (
    echo Compilation successful!
    echo.
    echo To run the application, use: java -cp "lib/*;src/main/java" src.main.java.ui.MainWindow
    echo Or run: run.bat
) else (
    echo Compilation failed!
    pause
)