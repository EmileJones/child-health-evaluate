import org.springframework.boot.gradle.tasks.bundling.BootJar

plugins {
    id("personal.sun.project.hospital.java-application-conventions")
    id("org.springframework.boot") version "3.1.7"
}

dependencies {
    implementation(project(":evaluate"))
    implementation(project(":utilities"))

    implementation("org.springdoc:springdoc-openapi-ui:1.7.0")

    // Aop
    implementation("org.springframework.boot:spring-boot-starter-aop:2.7.18")

    // web
    implementation("org.springframework.boot:spring-boot-starter:2.7.18")
    implementation("org.springframework.boot:spring-boot-starter-web:2.7.18")

    // Excel utilities
    implementation("org.apache.poi:poi:5.2.5")
    implementation("org.apache.poi:poi-ooxml:5.2.5")

    // servlet api
    compileOnly("jakarta.servlet:jakarta.servlet-api:6.0.0")
    implementation("com.auth0:java-jwt:4.2.1")

    // Date util
    implementation("joda-time:joda-time:2.12.7")
}

application {
    // Define the main class for the application.
    mainClass.set("personal.sun.project.hospital.webserver.MyWebServer")
}

tasks.named<BootJar>("bootJar") {
    // 配置打包任务
    mainClass = "personal.sun.project.hospital.webserver.MyWebServer" // 替换为你的主类名
    archiveFileName = "my-application.jar" // 修改为你想要的 JAR 文件名
}

tasks.withType<JavaCompile> {
    options.encoding = "UTF-8" // 设置编译编码为 UTF-8，这里以 UTF-8 为例
}