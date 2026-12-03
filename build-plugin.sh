#!/usr/bin/env bash
set -euo pipefail

echo "=================================================================="
echo "  HPE Morpheus VM Essentials — Winter Edition Builder (v1.1.3)"
echo "=================================================================="

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
cd "$SCRIPT_DIR"

if [ -z "${JDK_HOME:-}" ]; then
    for candidate in \
        "${JAVA_HOME:-}" \
        "$(find /tmp/build-tools -maxdepth 3 -type d -name "Home" 2>/dev/null | head -n 1 || true)" \
        "/opt/homebrew/opt/openjdk@11/libexec/openjdk.jdk/Contents/Home" \
        "/opt/homebrew/opt/openjdk@17/libexec/openjdk.jdk/Contents/Home" \
        "/opt/homebrew/opt/openjdk/libexec/openjdk.jdk/Contents/Home" \
        "/usr/local/opt/openjdk@11/libexec/openjdk.jdk/Contents/Home" \
        "/usr/local/opt/openjdk@17/libexec/openjdk.jdk/Contents/Home" \
        "$(/usr/libexec/java_home 2>/dev/null || true)"; do
        if [ -n "$candidate" ] && [ -x "$candidate/bin/java" ] && [ -x "$candidate/bin/jar" ]; then
            JDK_HOME="$candidate"
            break
        fi
    done
    JDK_HOME="${JDK_HOME:-}"
fi

if [ -x "$JDK_HOME/bin/java" ] && [ -x "$JDK_HOME/bin/jar" ]; then
    JAVA_BIN="$JDK_HOME/bin/java"
    JAR_BIN="$JDK_HOME/bin/jar"
    GRADLE_CACHE="$HOME/.gradle/caches/modules-2/files-2.1"

    MORPHEUS_JAR=$(find "$GRADLE_CACHE/com.morpheusdata/morpheus-plugin-api/1.2.6" -name "morpheus-plugin-api-1.2.6.jar" | head -n 1)
    GROOVY_JAR=$(find "$GRADLE_CACHE/org.codehaus.groovy/groovy/3.0.21" -name "groovy-3.0.21.jar" | head -n 1)
    GROOVY_JSON_JAR=$(find "$GRADLE_CACHE/org.codehaus.groovy/groovy-json/3.0.21" -name "groovy-json-3.0.21.jar" | head -n 1)
    GROOVY_TEMPLATES_JAR=$(find "$GRADLE_CACHE/org.codehaus.groovy/groovy-templates/3.0.21" -name "groovy-templates-3.0.21.jar" | head -n 1)
    RXJAVA_JAR=$(find "$GRADLE_CACHE/io.reactivex.rxjava3/rxjava/3.1.7" -name "rxjava-3.1.7.jar" | head -n 1)
    REACTIVE_STREAMS_JAR=$(find "$GRADLE_CACHE/org.reactivestreams/reactive-streams" -name "*.jar" | head -n 1)
    SLF4J_JAR=$(find "$GRADLE_CACHE/org.slf4j/slf4j-api/1.7.36" -name "slf4j-api-1.7.36.jar" | head -n 1)

    CP="$MORPHEUS_JAR:$GROOVY_JAR:$GROOVY_JSON_JAR:$GROOVY_TEMPLATES_JAR:$RXJAVA_JAR:$REACTIVE_STREAMS_JAR:$SLF4J_JAR"

    rm -rf build
    mkdir -p build/classes build/libs

    echo "-> Compiling Groovy classes (target bytecode: Java 11)..."
    "$JAVA_BIN" -Dgroovy.target.bytecode=11 -cp "$CP" org.codehaus.groovy.tools.FileSystemCompiler \
        -classpath "$CP" \
        -d build/classes \
        src/main/groovy/com/hpe/morpheus/winter/WinterEditionPlugin.groovy \
        src/main/groovy/com/hpe/morpheus/winter/WinterEditionGlobalUIProvider.groovy

    echo "-> Copying resources (Handlebars templates & HPE SVG logos)..."
    cp -R src/main/resources/* build/classes/

    cat > build/MANIFEST.MF << 'EOF'
Manifest-Version: 1.0
Plugin-Class: com.hpe.morpheus.winter.WinterEditionPlugin
Plugin-Version: 1.1.3
Morpheus-Name: HPE VM Essentials - Winter Edition (Nordic Frost)
Morpheus-Organization: HPE Morpheus VM Essentials
Morpheus-Code: morpheus-winter-edition-plugin
Morpheus-Description: Seasonal winter overlay for standard HPE VME UI: multi-layer snow, icicles, snow-capped logo and buttons, holiday train, shoveler, and snow FX.
Morpheus-Logo: assets/hpe-winter-logo.svg
Morpheus-Logo-Dark: assets/hpe-winter-logo-dark.svg
Morpheus-Labels: UI, UX, Winter, Seasonal, Theme, VM Essentials, HPE
Morpheus-Repo: https://github.com/HewlettPackard/morpheus-winter-edition-plugin
Morpheus-Min-Appliance-Version: 6.0.0

EOF

    echo "-> Packaging morpheus-winter-edition-plugin-1.1.3-all.jar..."
    "$JAR_BIN" cfm build/libs/morpheus-winter-edition-plugin-1.1.3-all.jar build/MANIFEST.MF -C build/classes .
    cp -f build/libs/morpheus-winter-edition-plugin-1.1.3-all.jar ./morpheus-winter-edition-plugin-1.1.3-all.jar
elif command -v gradle >/dev/null 2>&1; then
    echo "-> Building plugin JAR via local Gradle..."
    gradle clean shadowJar
    cp -f build/libs/morpheus-winter-edition-plugin-1.1.3-all.jar ./morpheus-winter-edition-plugin-1.1.3-all.jar
elif command -v docker >/dev/null 2>&1; then
    echo "-> Building plugin JAR inside Docker (gradle:8.5-jdk11)..."
    docker run --rm -v "$(pwd)":/home/gradle/project -w /home/gradle/project gradle:8.5-jdk11 gradle clean shadowJar
    cp -f build/libs/morpheus-winter-edition-plugin-1.1.3-all.jar ./morpheus-winter-edition-plugin-1.1.3-all.jar
else
    echo "[!] Nebyl nalezen JDK ani Gradle ani Docker."
    exit 1
fi

echo ""
echo "✅ Hotovo! Výsledný plugin v1.1.3 pro import do HPE Morpheus VM Essentials najdete v:"
ls -lh build/libs/morpheus-winter-edition-plugin-1.1.3-all.jar ./morpheus-winter-edition-plugin-1.1.3-all.jar
echo "=================================================================="
