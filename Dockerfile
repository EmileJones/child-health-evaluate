FROM debian

WORKDIR /app
COPY . /app

RUN apt update
RUN apt install openjdk-17-jdk locales gradle -y
RUN rm -rf /var/lib/apt/lists/*

RUN locale-gen en_US.UTF-8

ENV LANG C.UTF-8
ENV LC_ALL C.UTF-8

RUN /app/gradlew bootJar

CMD ["java", "-Dspring.profiles.active=docker", "-jar", "webServer/build/libs/my-application.jar"]

