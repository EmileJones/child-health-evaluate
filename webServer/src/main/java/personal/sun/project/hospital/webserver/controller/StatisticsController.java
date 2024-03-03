package personal.sun.project.hospital.webserver.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import personal.sun.project.hospital.service.IStatisticsService;
import personal.sun.project.hospital.webserver.utilities.AuthenticateUtil;
import personal.sun.utils.DateUtil;

import java.io.InputStream;
import java.util.Date;

@RestController
public class StatisticsController {

    @Autowired
    private IStatisticsService statisticsService;

    @GetMapping("/patients")
    public ResponseEntity<InputStreamResource> getPatients() {
        Long userId = AuthenticateUtil.getUserId();
        InputStream patientBill = statisticsService.getPatientBill(DateUtil.getYear(new Date()) - 1, userId);

        return ResponseEntity.ok()
                .header("Content-Disposition", "attachment;filename=result.xlsx")
                .header("transfer-encoding", "UTF-8")
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(new InputStreamResource(patientBill));
    }
}
