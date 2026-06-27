# logbacktest

Interaktives CLI-Tool zum Testen von Logback-Konfigurationen und Logstash-Verbindungen auf einer Plattform.

## Zweck

Dieses Tool ermöglicht es, Logback-Konfigurationen lokal zu überprüfen, bevor sie in einer Produktionsumgebung eingesetzt werden:

- Lokales Logging in eine rotierende Datei (`logbacktester.log`)
- Optionale JSON-Weiterleitung an einen Logstash-Endpunkt via TCP (wenn `LOGSTASH` gesetzt ist)
- Steuerbare Ausgabe über CLI-Parameter (Nachricht, Anzahl, Level, Intervall)

## Depends on

ELK stack: https://github.com/wlanboy/Dockerfiles/tree/master/Elk

## Build

```bash
mvn package
```

## Run

### Environment variables

Ohne `LOGSTASH` wird nur lokal in die Datei geloggt. Mit gesetzter Variable wird zusätzlich JSON an Logstash gesendet:

```bash
export LOGSTASH=127.0.0.1:5000
```

### Parameter

| Parameter | Default | Beschreibung |
|-----------|---------|--------------|
| `--message` | `Hello` | Log-Nachricht |
| `--count` | `1` | Anzahl der Log-Einträge |
| `--level` | `INFO` | Log-Level: `INFO`, `WARN`, `ERROR`, `DEBUG` |
| `--interval` | `0` | Pause zwischen Einträgen in Millisekunden |

### Windows
```bash
java -jar target\logbacktester-0.1.1-SNAPSHOT.jar --message="test" --count=10 --level=INFO
```

### Linux
```bash
java -jar target/logbacktester-0.1.1-SNAPSHOT.jar --message="test" --count=10 --level=INFO
```

### Beispiele

Einzelnen WARN-Eintrag senden:
```bash
java -jar target/logbacktester-0.1.1-SNAPSHOT.jar --message="Warnung" --level=WARN
```

100 ERROR-Einträge mit 50 ms Pause zum Testen von Logstash unter Last:
```bash
java -jar target/logbacktester-0.1.1-SNAPSHOT.jar --message="Fehler" --count=100 --level=ERROR --interval=50
```

Alle Log-Level nacheinander testen (Linux):
```bash
for level in DEBUG INFO WARN ERROR; do
  java -jar target/logbacktester-0.1.1-SNAPSHOT.jar --message="Level-Test $level" --level=$level
done
```
