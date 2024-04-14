package personal.sun.project.hospital.webserver.controller;

import org.apache.poi.ss.usermodel.Workbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import personal.sun.project.hospital.service.IStatisticsFileService;
import personal.sun.project.hospital.webserver.utilities.AuthenticateUtil;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Objects;

@RestController
public class StatisticsController {
    private final static Logger logger = LoggerFactory.getLogger(StatisticsController.class);
    @Autowired
    private IStatisticsFileService statisticsService;

    @GetMapping("/patients")
    public void getPatients(Integer year, HttpServletResponse response) throws IOException {
        Long userId = AuthenticateUtil.getUserId();
        Workbook patientBill = statisticsService.getPatientBill(Objects.requireNonNull(year), userId);
        response.setHeader("Content-Disposition", "attachment;filename=patient.xlsx");
        response.setHeader("transfer-encoding", "UTF-8");
        response.setStatus(HttpStatus.OK.value());
        response.setContentType(MediaType.APPLICATION_OCTET_STREAM.toString());
        patientBill.write(response.getOutputStream());
        response.getOutputStream().flush();
    }

    @GetMapping("/statistics")
    public void getStatistics(Integer year, HttpServletResponse response) throws IOException {
        Long userId = AuthenticateUtil.getUserId();
        Workbook patientBill = statisticsService.getStatisticsFile(Objects.requireNonNull(year), userId);
        response.setHeader("Content-Disposition", "attachment;filename=patient.xlsx");
        response.setHeader("transfer-encoding", "UTF-8");
        response.setStatus(HttpStatus.OK.value());
        response.setContentType(MediaType.APPLICATION_OCTET_STREAM.toString());
        patientBill.write(response.getOutputStream());
        response.getOutputStream().flush();
    }
}
