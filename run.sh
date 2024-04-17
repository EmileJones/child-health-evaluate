#!/bin/bash

cd $(dirname $(realpath "$0"))
./gradlew bootJar
java -Dspring.profiles.active=prod -jar webServer/build/libs/my-application.jar