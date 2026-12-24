#!/bin/bash
set -e
rm -rf out
javac -encoding UTF-8 -d out src/*.java test/*.java
java -cp out FlightTest
