package personal.sun.project.hospital.webserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication(scanBasePackages = {"personal.sun.project.hospital"})
@EnableScheduling
public class MyWebServer {
    public static void main(String[] args) {
        SpringApplication.run(MyWebServer.class, args);
    }
}
