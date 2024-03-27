package personal.sun.project.hospital.statistics;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import personal.sun.project.hospital.service.IStatisticsFileService;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

@SpringBootTest
public class StatisticsServiceTest {
    @Autowired
    private IStatisticsFileService service;

    @Test
    public void shouldPatientsBill() {
        InputStream patientBill = service.getPatientBill(2023, 1L);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream("结果.xlsx");
            patientBill.transferTo(fileOutputStream);
            fileOutputStream.close();
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
