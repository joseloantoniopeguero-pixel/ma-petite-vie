#!/bin/bash
set -x
mkdir -p capturas
adb install -r app/build/outputs/apk/debug/app-debug.apk
adb shell cmd package compile -m speed -f com.mapetitevie.app
adb shell settings put global hide_error_dialogs 1
sleep 30
P=com.mapetitevie.app/.MainActivity
adb shell am start -n $P; sleep 8; adb exec-out screencap -p > capturas/accueil.png
adb shell am force-stop com.mapetitevie.app
adb shell am start -n $P --es demo editeur; sleep 8; adb exec-out screencap -p > capturas/editeur.png
# changer d'onglet : coiffure (au milieu de l'écran, rangée des onglets)
for age in 0 4 9 13 17 25 70; do
  adb shell am force-stop com.mapetitevie.app
  adb shell am start -n $P --es demo $age; sleep 9
  adb exec-out screencap -p > capturas/vie_$age.png
done
adb logcat -d -v brief | grep -E "AndroidRuntime|FATAL|mapetitevie" | tail -n 80 > capturas/logcat.txt || true
