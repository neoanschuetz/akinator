#!/bin/bash
cd "$(dirname "$0")"
./gradlew installDist -q
exec build/install/akinator/bin/akinator
