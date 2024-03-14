package personal.sun.project.hospital.webserver.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class VersionController {
    @Value("${hospital.version}")
    private String version;

    @GetMapping("/version")
    public String getVersion() {
        return version;
    }
}
