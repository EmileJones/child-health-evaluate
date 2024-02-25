package personal.sun.project.hospital.webserver.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import personal.sun.project.hospital.enumeration.InspectType;
import personal.sun.project.hospital.service.IAssessFileService;
import personal.sun.project.hospital.webserver.utilities.AuthenticateUtil;

import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;

@RestController
public class AssessController {

    @Autowired
    private IAssessFileService assessFileService;

    @PostMapping("/assess")
    public ResponseEntity<InputStreamResource> assessChild(MultipartFile file, InspectType type) throws IOException {
        InputStream inputStream = assessFileService.assessFile(Objects.requireNonNull(file).getInputStream(), Objects.requireNonNull(type), AuthenticateUtil.getUserId());
        // 构建ResponseEntity并返回
        return ResponseEntity.ok()
                .header("Content-Disposition", "attachment;filename=result.xlsx")
                .header("transfer-encoding", "UTF-8")
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(new InputStreamResource(inputStream));
    }
}
