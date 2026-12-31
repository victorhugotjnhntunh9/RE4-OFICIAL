#!/data/data/com.termux/files/usr/bin/bash
set -e
cd ~/UltraPort
SDK=android/platforms/android-34/android-34/android.jar
mkdir -p build/classes build/dex
rm -rf build/classes/* build/dex/*
echo "Compilando RE4 Official..."
javac -source 8 -target 8 -classpath "$SDK" -d build/classes app/src/main/java/com/ultraport/MainActivity.java
d8 --lib "$SDK" --output build/dex build/classes/com/ultraport/MainActivity.class
aapt2 link -o build/UltraPort-unsigned.apk -I "$SDK" --manifest app/src/main/AndroidManifest.xml --min-sdk-version 23 --target-sdk-version 34
cp build/UltraPort-unsigned.apk build/UltraPort-with-dex.apk
(cd build/dex && zip -q -u ../UltraPort-with-dex.apk classes.dex)
zipalign -f 4 build/UltraPort-with-dex.apk build/UltraPort-aligned.apk
if [ ! -f build/ultraport.keystore ]; then
 keytool -genkeypair -keystore build/ultraport.keystore -alias ultraport -keyalg RSA -keysize 2048 -validity 10000 -storepass android -keypass android -dname "CN=RE4 Official"
fi
apksigner sign --ks build/ultraport.keystore --ks-key-alias ultraport --ks-pass pass:android --key-pass pass:android --out build/RE4-Official.apk build/UltraPort-aligned.apk
apksigner verify build/RE4-Official.apk
echo "APK GERADO:"
ls -lh build/RE4-Official.apk
