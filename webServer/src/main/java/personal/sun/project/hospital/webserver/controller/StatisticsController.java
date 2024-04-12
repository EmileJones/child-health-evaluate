package personal.sun.project.hospital.webserver.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import personal.sun.project.hospital.service.IStatisticsFileService;
import personal.sun.project.hospital.webserver.utilities.AuthenticateUtil;

import java.io.InputStream;
import java.util.Objects;

@RestController
public class StatisticsController {
    private final static Logger logger = LoggerFactory.getLogger(StatisticsController.class);
    @Autowired
    private IStatisticsFileService statisticsService;

    @GetMapping("/patients")
    public ResponseEntity<InputStreamResource> getPatients(Integer year) {
        Long userId = AuthenticateUtil.getUserId();
        InputStream patientBill = statisticsService.getPatientBill(Objects.requireNonNull(year), userId);
        return ResponseEntity.ok()
                .header("Content-Disposition", "attachment;filename=" + year + "patients" + ".xlsx")
                .header("transfer-encoding", "UTF-8")
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(new InputStreamResource(patientBill));
    }

    @GetMapping("/statistics")
    public ResponseEntity<InputStreamResource> getStatistics(Integer year) {
        Long userId = AuthenticateUtil.getUserId();
        InputStream patientBill = statisticsService.getStatisticsFile(Objects.requireNonNull(year), userId);
        return ResponseEntity.ok()
                .header("Content-Disposition", "attachment;filename=" + year + "statistics" + ".xlsx")
                .header("transfer-encoding", "UTF-8")
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(new InputStreamResource(patientBill));
    }
}
