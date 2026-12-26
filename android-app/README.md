# TRADING INTELLIGENCE AI – Android-App

Native Android-App (Java + Android WebView) für das bestehende Trading-Dashboard.

## Eigenschaften
- Eigenständiges App-Symbol und App-Name
- Startet direkt die persönliche Dashboard-Ansicht
- WebView-DOM-Storage bleibt auf dem Gerät erhalten (lokale Positions- und Watchlistdaten)
- JSON-Positionsimport über den Android-Dateiauswahldialog
- Externe Links öffnen im Browser
- HTTPS-only, keine Kamera-/Mikrofonberechtigungen, kein Android-Backup
- Zurück-Taste navigiert innerhalb des Dashboards zurück

## Build
Android Gradle Plugin 9.5.0, Gradle 9.6.0, Java 17, compileSdk 36 und targetSdk 36.
Das Projekt kann über Android Studio geöffnet werden. Alternativ erzeugt der Workflow "Build Android APK" ein installierbares Debug-APK.

## Datenschutz
Die App lädt die Dashboard-Webseite über HTTPS. Das WebView hat einen eigenen lokalen Speicher, getrennt vom Chrome-Speicher. Eigene Positionen werden daher im App-eigenen Dashboard separat importiert oder eingetragen. Die Werte werden nicht in den Android-App-Quellcode eingebettet. Deinstallieren oder App-Daten löschen entfernt den lokalen WebView-Speicher.
