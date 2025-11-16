[![Java CI with Maven](https://github.com/wlanboy/logbacktest/actions/workflows/maven.yml/badge.svg)](https://github.com/wlanboy/logbacktest/actions/workflows/maven.yml)

# logbacktest
Simple CLI tool to test logback on localhost

## Dependencies
At least: Java 21 and Maven 3.6

## Build Simple logback tool
mvn package -DskipTests=true

## Depends on
Elk stack: https://github.com/wlanboy/Dockerfiles/tree/master/Elk

## Run Simple logback tool
### Environment variables
```bash
export LOGBACKSERVER=127.0.0.1:5000
export LOGSTASH=127.0.0.1:5000

### Windows
java -jar target\logbacktester-0.1.1-SNAPSHOT.jar

### Linux (service enabled)
./target/logbacktester-0.1.1-SNAPSHOT.jar start
```
