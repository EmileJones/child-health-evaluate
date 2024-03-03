plugins {
    // Apply the java Plugin to add support for Java.
    java
}

repositories {
    // Use Maven Central for resolving dependencies.
    mavenCentral()
}

dependencies {
    constraints {
        // Define dependency versions as constraints
        implementation("org.apache.commons:commons-text:1.10.0")
    }

    // test
    testImplementation("org.springframework.boot:spring-boot-starter-test:2.7.18")

    // jwt
    implementation("com.auth0:java-jwt:4.2.1")

    // gson
    implementation("com.google.code.gson:gson:2.8.8")

    // Excel utilities
    implementation("org.apache.poi:poi:5.2.5")
    implementation("org.apache.poi:poi-ooxml:5.2.5")

    // Date util
    implementation("joda-time:joda-time:2.12.7")
}

tasks.named<Test>("test") {
    // Use JUnit Platform for unit tests.
    useJUnitPlatform()
}

tasks.withType<JavaCompile> {
    options.encoding = "UTF-8" // 设置编译编码为 UTF-8，这里以 UTF-8 为例
}
