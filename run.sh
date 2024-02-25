#!/bin/bash

cd $(dirname $(realpath "$0"))
./gradlew bootJar
java -Dspring.profiles.active=dev -jar webServer/build/libs/my-application.jar