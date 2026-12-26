@echo off
setlocal EnableDelayedExpansion

echo.
echo ==================================================
echo [%date% %time%] 编译脚本开始
echo ==================================================
echo.

:: ===========================
:: GraalVM（仅当前脚本生效）
:: ===========================
set "GRAALVM_HOME=D:\java\graalvm-25.1.3+9.1_windows"
set "JAVA_HOME=%GRAALVM_HOME%"

:: ===========================
:: Maven（仅当前脚本生效）
:: ===========================
set "MAVEN_HOME=D:\java\apache-maven-3.9.6"

:: PATH
set "PATH=%JAVA_HOME%\bin;%MAVEN_HOME%\bin;%PATH%"

echo [INFO] JAVA_HOME=%JAVA_HOME%
echo [INFO] MAVEN_HOME=%MAVEN_HOME%
echo.

echo ================= JAVA =================
where java
call java -version
echo ERRORLEVEL=!errorlevel!
echo.

echo ================= MAVEN =================
where mvn
call mvn -version
echo ERRORLEVEL=!errorlevel!
echo.

echo ================= 编码 =================
chcp 65001 >nul 2>&1
echo 当前代码页：
chcp
echo.

echo ================= 开始 Maven 编译 =================
echo [INFO] 执行：mvn clean compile package
call mvn clean compile package

echo.
echo [INFO] Maven执行完成
echo ERRORLEVEL=!errorlevel!
echo.

if !errorlevel! neq 0 (
    echo [ERROR] Maven 构建失败
    pause
    exit /b !errorlevel!
)

echo ================= 查找Jar =================

set "max_jar="

for /f "delims=" %%f in ('dir /b /s /o-s "target\*.jar" 2^>nul') do (
    echo [INFO] 找到Jar：%%f
    set "max_jar=%%f"
    goto :foundJar
)

:foundJar

if not defined max_jar (
    echo [ERROR] target目录没有找到Jar文件
    pause
    exit /b 1
)

echo.
echo [INFO] 使用Jar：
echo !max_jar!
echo.

echo ================= Native Image Agent =================

call java ^
-agentlib:native-image-agent=config-output-dir=src/main/resources/META-INF/native-image ^
-jar "!max_jar!"

echo.
echo [INFO] Native Agent执行完成
echo ERRORLEVEL=!errorlevel!

echo.
echo ==================================================
echo [%date% %time%] 脚本执行结束
echo ==================================================
pause

endlocal