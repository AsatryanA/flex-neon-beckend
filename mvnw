#!/bin/sh
# Maven Wrapper script
# https://maven.apache.org/wrapper/

set -euf
[ "${MVNW_VERBOSE-}" != true ] || set -x

# OS specific support
case "$(uname -s)" in
  CYGWIN* | MINGW* | MSYS*) cygwin=true ;;
  *) cygwin=false ;;
esac

# Determine the Java command to use to start the JVM
if [ -n "${JAVA_HOME-}" ] ; then
  if [ -x "$JAVA_HOME/jre/sh/java" ] ; then
    JAVACMD="$JAVA_HOME/jre/sh/java"
  else
    JAVACMD="$JAVA_HOME/bin/java"
  fi
  if [ ! -x "$JAVACMD" ] ; then
    echo "ERROR: JAVA_HOME is set to an invalid directory: $JAVA_HOME" >&2
    exit 1
  fi
else
  JAVACMD="$(which java)" || JAVACMD=java
fi

# Find project base directory
MAVEN_PROJECTBASEDIR="${MAVEN_BASEDIR:-$(cd "$(dirname "$0")" && pwd)}"
MAVEN_OPTS="${MAVEN_OPTS:-}"

# Download maven-wrapper.jar if not present
WRAPPER_JAR="$MAVEN_PROJECTBASEDIR/.mvn/wrapper/maven-wrapper.jar"
WRAPPER_URL="https://repo.maven.apache.org/maven2/org/apache/maven/wrapper/maven-wrapper/3.2.0/maven-wrapper-3.2.0.jar"

if [ ! -f "$WRAPPER_JAR" ]; then
  if command -v curl > /dev/null 2>&1; then
    curl -f -L -o "$WRAPPER_JAR" "$WRAPPER_URL" 2>/dev/null
  elif command -v wget > /dev/null 2>&1; then
    wget -O "$WRAPPER_JAR" "$WRAPPER_URL" 2>/dev/null
  fi
fi

if [ -f "$WRAPPER_JAR" ]; then
  exec "$JAVACMD" \
    $MAVEN_OPTS \
    -jar "$WRAPPER_JAR" \
    "-Dmaven.multiModuleProjectDirectory=$MAVEN_PROJECTBASEDIR" \
    "$@"
else
  # Fallback: try using mvn directly
  if command -v mvn > /dev/null 2>&1; then
    exec mvn "$@"
  fi
  # Fallback: download and extract Maven
  MAVEN_HOME="$MAVEN_PROJECTBASEDIR/.mvn/wrapper/apache-maven-3.9.6"
  if [ ! -d "$MAVEN_HOME" ]; then
    DIST_URL="https://repo.maven.apache.org/maven2/org/apache/maven/apache-maven/3.9.6/apache-maven-3.9.6-bin.tar.gz"
    mkdir -p "$MAVEN_PROJECTBASEDIR/.mvn/wrapper"
    if command -v curl > /dev/null 2>&1; then
      curl -f -L "$DIST_URL" | tar -xz -C "$MAVEN_PROJECTBASEDIR/.mvn/wrapper/"
    elif command -v wget > /dev/null 2>&1; then
      wget -O - "$DIST_URL" | tar -xz -C "$MAVEN_PROJECTBASEDIR/.mvn/wrapper/"
    else
      echo "ERROR: Cannot download Maven. Install curl or wget." >&2
      exit 1
    fi
  fi
  exec "$MAVEN_HOME/bin/mvn" \
    "-Dmaven.multiModuleProjectDirectory=$MAVEN_PROJECTBASEDIR" \
    "$@"
fi
