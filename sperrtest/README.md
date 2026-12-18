# Finstagram – Test-App

Minimale Android-App mit einer WebView. Zwei Knöpfe:

- **Testseite** – lädt eine harmlose Seite (example.com). Zeigt, ob eine
  WebView-App auf dem Gerät überhaupt laden darf.
- **Instagram** – lädt instagram.com. Zeigt, ob die Sperre des Geräts greift.

Die Statuszeile oben meldet „Fertig geladen" oder einen Fehler.

## Bauen – zwei Wege

### A) Über GitHub (empfohlen, ohne lokale Installation)
1. Dieses Projekt in ein neues GitHub-Repo hochladen.
2. GitHub baut automatisch (Workflow `.github/workflows/build.yml`).
3. Reiter **Actions** → den Lauf anklicken → unten unter **Artifacts** die
   `finstagram-debug-apk` herunterladen.
4. ZIP entpacken, die `app-debug.apk` aufs Telefon kopieren und installieren
   (Installation aus unbekannten Quellen muss erlaubt sein).

### B) Lokal mit Android Studio
Projektordner öffnen → „Run" bzw. „Build APK". Android Studio bringt das
nötige SDK selbst mit.

## Paketnamen ändern („anderes Paket")
Steht in `app/build.gradle` → `namespace` und `applicationId`.
Wenn du ihn änderst, auch den Ordner unter
`app/src/main/java/...` und die `package`-Zeile ganz oben in
`MainActivity.java` passend mitändern.

## Icon austauschen
Liegt als `ic_launcher.png` in den `app/src/main/res/mipmap-*`-Ordnern.
Einfach durch eigene PNGs gleicher Größe ersetzen.
