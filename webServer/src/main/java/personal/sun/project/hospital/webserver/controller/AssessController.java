package personal.sun.project.hospital.webserver.controller;

import org.apache.poi.ss.usermodel.Workbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import personal.sun.project.hospital.service.IAssessFileService;
import personal.sun.project.hospital.webserver.utilities.AuthenticateUtil;

import javax.servlet.http.HttpServletResponse;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Objects;

@RestController
public class AssessController {
    private final static Logger logger = LoggerFactory.getLogger(AssessController.class);
    @Autowired
    private IAssessFileService assessFileService;

    @PostMapping("/assess")
    public byte[] assessChild(MultipartFile file, HttpServletResponse response) throws IOException {
        Workbook workbook = assessFileService.assessFile(Objects.requireNonNull(file, "文件不能为空").getInputStream(), AuthenticateUtil.getUserId());
        // 构建ResponseEntity并返回
        response.setHeader("Content-Disposition", "attachment;filename=result.xlsx");
        response.setHeader("transfer-encoding", "UTF-8");
        response.setStatus(HttpStatus.OK.value());
        response.setContentType(MediaType.APPLICATION_OCTET_STREAM.toString());
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        workbook.write(byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }
}
