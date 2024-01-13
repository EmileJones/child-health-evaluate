import org.springframework.boot.gradle.tasks.bundling.BootJar

plugins {
    id("personal.sun.project.hospital.java-application-conventions")
    id("org.springframework.boot") version "3.1.7"
}

dependencies {
    implementation("org.springframework.boot:spring-boot-starter-web:3.1.7")
    testImplementation("org.springframework.boot:spring-boot-starter-test:3.1.7")
    implementation("org.mybatis.spring.boot:mybatis-spring-boot-starter:3.0.3")
    implementation("com.mysql:mysql-connector-j:8.2.0")
    implementation("com.google.code.gson:gson:2.10.1")
}

application {
    // Define the main class for the application.
    mainClass.set("com.emilejones.project.hospital.webserver.MyWebServer")
}

tasks.named<BootJar>("bootJar") {
    // 配置打包任务
    mainClass = "com.emilejones.project.hospital.webserver.MyWebServer" // 替换为你的主类名
    archiveFileName = "my-application.jar" // 修改为你想要的 JAR 文件名
}