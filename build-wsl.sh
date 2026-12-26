#!/bin/bash

set -e

echo "====================================="
echo " GraalVM Native Build (WSL)"
echo "====================================="
echo

# GraalVM
export GRAALVM_HOME="/mnt/d/java/graalvm-25.1.3+9.1_linux"
export JAVA_HOME="$GRAALVM_HOME"

# Maven
export MAVEN_HOME="/mnt/d/java/apache-maven-3.9.6-linux"

export PATH="$JAVA_HOME/bin:$MAVEN_HOME/bin:$PATH"

PROJECT="/mnt/d/IdeaProjects/xbatis-spring-boot-native-image-demo"

cd "$PROJECT"

echo "===== Java ====="
java -version
echo

echo "===== Native Image ====="
native-image --version
echo

echo "===== Maven ====="
mvn -version
echo

echo "===== Clean ====="
mvn clean
echo

echo "===== Native Compile ====="
mvn clean -Pnative native:compile -DskipTests -DskipNativeTests

OUTPUT="target/xbatis-spring-boot-native-image-demo"

echo
echo "===== Result ====="

if [ ! -f "$OUTPUT" ]; then
    echo "Native executable not generated."
    exit 1
fi

ls -lh "$OUTPUT"
echo
file "$OUTPUT"

echo
echo "====================================="
echo "Build Success"
echo "====================================="
echo "Executable: $PROJECT/$OUTPUT"