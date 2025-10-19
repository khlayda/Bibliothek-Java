# Bibliotheksverwaltungssystem

Ein Abschlussprojekt zur Entwicklung eines digitalen Systems zur Verwaltung von Buchausleihen und -rückgaben.

## Projektbeschreibung

Dieses Projekt implementiert ein vollständiges Bibliotheksverwaltungssystem mit rollenbasiertem Zugriff und einer grafischen Benutzeroberfläche.

Ziel ist es, den Prozess der Buchausleihe und -rückgabe zu digitalisieren und sowohl für Leser als auch Bibliothekare eine intuitive Oberfläche bereitzustellen.

## Hauptfunktionen

- Verwaltung von Büchern (Anzeigen, Bearbeiten, Löschen)
- Benutzeranmeldung mit Benutzername und Passwort (inkl. Passwortverschlüsselung)
- Ausleihe und Rückgabe von Büchern mit Statusaktualisierung:
  - Ausgeliehen
  - Zurückgegeben
  - Überfällig
- Nutzung eines Singleton-Patterns für den Datenbankzugriff
- Speicherung aller Daten in einer MySQL-Datenbank
- Benutzerfreundliche grafische Oberfläche mit JavaFX

## Benutzerrollen

**Leser:**
- Bücher ausleihen
- Status der eigenen Ausleihen einsehen

**Bibliothekar:**
- Verwaltung der Buchdaten
- Verwaltung und Statusänderung von Ausleihen

## Verwendete Technologien

- Java
- JavaFX
- MySQL
- JDBC
- MVC-Architektur
- Singleton-Pattern

## Hinweise

- Die Anwendung erfordert eine konfigurierte MySQL-Datenbank und gültige Zugangsdaten.
- Die Passwortverwaltung erfolgt verschlüsselt.
- Das Projekt ist modular aufgebaut und lässt sich leicht erweitern.

---

Erstellt von Khouloud Sghaier – Abschlussprojekt
