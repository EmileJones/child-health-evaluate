package personal.sun.project.hospital.webserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {"personal.sun.project.hospital"})
public class MyWebServer {

    public static void main(String[] args) {
        SpringApplication.run(MyWebServer.class, args);
    }
}
