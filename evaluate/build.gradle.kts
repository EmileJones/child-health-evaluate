plugins {
    id("personal.sun.project.hospital.java-library-conventions")
}

dependencies {

    implementation(project(":utilities"))

    // Spring boot
    implementation("org.springframework.boot:spring-boot-starter:2.7.18")

    // color logback
    implementation("org.logback-extensions:logback-ext-spring:0.1.4")

    // mysqlDB
    implementation("org.mybatis.spring.boot:mybatis-spring-boot-starter:2.3.2")
    implementation("org.springframework.boot:spring-boot-starter-jdbc:2.7.18")
    implementation("com.mysql:mysql-connector-j:8.3.0")

    // Excel utilities
    implementation("org.apache.poi:poi:5.2.5")
    implementation("org.apache.poi:poi-ooxml:5.2.5")

    implementation("org.apache.commons:commons-collections4:4.4")
    // test
    testImplementation("org.springframework.boot:spring-boot-starter-test:2.7.18")

    // Date util
    implementation("joda-time:joda-time:2.12.7")
}

tasks.withType<JavaCompile> {
    options.encoding = "UTF-8" // 设置编译编码为 UTF-8，这里以 UTF-8 为例
}