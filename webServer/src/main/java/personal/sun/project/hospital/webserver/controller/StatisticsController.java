package personal.sun.project.hospital.webserver.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.apache.poi.ss.usermodel.Workbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import personal.sun.project.hospital.service.IStatisticsFileService;
import personal.sun.project.hospital.webserver.entity.vo.R;
import personal.sun.project.hospital.webserver.utilities.AuthenticateUtil;
import personal.sun.utils.CompressUtil;

import javax.servlet.http.HttpServletResponse;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Objects;

@Tag(name = "统计")
@RestController
public class StatisticsController {
    private final static Logger logger = LoggerFactory.getLogger(StatisticsController.class);
    @Autowired
    private IStatisticsFileService statisticsService;

    @Operation(summary = "导出患者台账", description = "按年份导出患者台账，返回 base64 编码文件。")
    @GetMapping("/patients")
    public R getPatients(Integer year) throws IOException {
        Long userId = AuthenticateUtil.getUserId();
        Workbook patientBill = statisticsService.getPatientBill(Objects.requireNonNull(year), userId);
        byte[] base64FileBytes;
        try(ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream()) {
            patientBill.write(byteArrayOutputStream);
            base64FileBytes = CompressUtil.encoderBase64( byteArrayOutputStream.toByteArray());
        }
        return R.success("ok", new String(base64FileBytes));
    }

    @Operation(summary = "导出统计报表", description = "按年份导出统计报表，返回 base64 编码文件。")
    @GetMapping("/statistics")
    public R getStatistics(Integer year) throws IOException {
        Long userId = AuthenticateUtil.getUserId();
        Workbook patientBill = statisticsService.getStatisticsFile(Objects.requireNonNull(year), userId);
        byte[] base64FileBytes;
        try(ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream()) {
            patientBill.write(byteArrayOutputStream);
            base64FileBytes = CompressUtil.encoderBase64( byteArrayOutputStream.toByteArray());
        }
        return R.success("ok", new String(base64FileBytes));
    }
}
