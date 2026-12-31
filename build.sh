#!/data/data/com.termux/files/usr/bin/bash
set -e
ROOT="$(cd "$(dirname "$0")" && pwd)"
cd "$ROOT"

SDK="$ROOT/android/platforms/android-34/android-34/android.jar"
KEYSTORE="$ROOT/build/ultraport.keystore"

# O SDK e a chave já existentes em UltraPort podem ser reutilizados ao compilar em RE4-SYNC.
if [ ! -f "$SDK" ] && [ -f "$HOME/UltraPort/android/platforms/android-34/android-34/android.jar" ]; then
  SDK="$HOME/UltraPort/android/platforms/android-34/android-34/android.jar"
fi
if [ ! -f "$KEYSTORE" ] && [ -f "$HOME/UltraPort/build/ultraport.keystore" ]; then
  KEYSTORE="$HOME/UltraPort/build/ultraport.keystore"
fi

if [ ! -f "$SDK" ]; then
  echo "ERRO: android.jar não encontrado. Verifique a instalação do Android SDK."
  exit 1
fi

mkdir -p build/classes build/dex
rm -rf build/classes/* build/dex/*
echo "Compilando RE4 Official..."
javac -source 8 -target 8 -classpath "$SDK" -d build/classes app/src/main/java/com/ultraport/MainActivity.java
d8 --lib "$SDK" --output build/dex build/classes/com/ultraport/MainActivity.class
aapt2 link -o build/RE4-unsigned.apk -I "$SDK" --manifest app/src/main/AndroidManifest.xml --min-sdk-version 23 --target-sdk-version 34
cp build/RE4-unsigned.apk build/RE4-with-dex.apk
(cd build/dex && zip -q -u ../RE4-with-dex.apk classes.dex)
zipalign -f 4 build/RE4-with-dex.apk build/RE4-aligned.apk

if [ ! -f "$KEYSTORE" ]; then
  mkdir -p "$(dirname "$KEYSTORE")"
  keytool -genkeypair -keystore "$KEYSTORE" -alias ultraport -keyalg RSA -keysize 2048 -validity 10000 -storepass android -keypass android -dname "CN=RE4 Official"
fi

apksigner sign --ks "$KEYSTORE" --ks-key-alias ultraport --ks-pass pass:android --key-pass pass:android --out build/RE4-Official.apk build/RE4-aligned.apk
apksigner verify build/RE4-Official.apk
echo "APK GERADO:"
ls -lh build/RE4-Official.apk
