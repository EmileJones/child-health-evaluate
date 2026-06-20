package personal.sun.project.hospital.webserver.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "系统")
@RestController
public class VersionController {
    @Value("${hospital.version}")
    private String version;

    @Operation(summary = "获取系统版本")
    @GetMapping("/version")
    public String getVersion() {
        return version;
    }
}
