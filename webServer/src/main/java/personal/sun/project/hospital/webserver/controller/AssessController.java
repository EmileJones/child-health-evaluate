package personal.sun.project.hospital.webserver.controller;

import org.apache.poi.ss.usermodel.Workbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import personal.sun.project.hospital.entity.vo.BasicPhysicalAssessResult;
import personal.sun.project.hospital.entity.vo.BasicPhysicalInfo;
import personal.sun.project.hospital.service.IAssessFileService;
import personal.sun.project.hospital.service.IAssessService;
import personal.sun.project.hospital.webserver.entity.vo.R;
import personal.sun.project.hospital.webserver.utilities.AuthenticateUtil;
import personal.sun.utils.CompressUtil;

import javax.servlet.http.HttpServletResponse;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Objects;

@RestController
public class AssessController {
    private final static Logger logger = LoggerFactory.getLogger(AssessController.class);
    @Autowired
    private IAssessFileService assessFileService;

    @Autowired
    private IAssessService assessService;

    @PostMapping("/assess")
    public R assessChild(MultipartFile file, HttpServletResponse response) throws IOException {
        Workbook workbook = assessFileService.assessFile(Objects.requireNonNull(file, "文件不能为空").getInputStream(), AuthenticateUtil.getUserId());
        byte[] fileNameBase64 = CompressUtil.encoderBase64(file.getOriginalFilename().getBytes(StandardCharsets.UTF_8));
        response.setHeader("transfer-encoding", "UTF-8");
        response.setStatus(HttpStatus.OK.value());
        response.setContentType(MediaType.APPLICATION_OCTET_STREAM.toString());
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        workbook.write(byteArrayOutputStream);
        byte[] fileBase64 = CompressUtil.encoderBase64(byteArrayOutputStream.toByteArray());
        return R.success("ok", new String(fileBase64));
    }

    @GetMapping("/free/preview-inspect/assess")
    public R assessBasicPhysicalStatus(BasicPhysicalInfo info){
        BasicPhysicalAssessResult basicPhysicalAssessResult = assessService.assessBasicPhysicalStatus(info);
        return R.success(basicPhysicalAssessResult);
    }
}
