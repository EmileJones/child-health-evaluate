package personal.sun.project.hospital.statistics;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import personal.sun.project.hospital.service.IStatisticsFileService;
import personal.sun.project.hospital.service.IStatisticsService;
import personal.sun.project.hospital.statistics.sheetwriter.PatientsWriter;
import personal.sun.project.hospital.statistics.sheetwriter.RefractionPatientsWriter;

import java.io.InputStream;

/**
 * @author sunhongfei
 */
@Service
public class StatisticsFileService implements IStatisticsFileService {
    @Autowired
    private IStatisticsService statisticsService;

    @Override
    public InputStream getStatisticsFile(int year, Long userId) {
        ExcelWriter excelWriter = new ExcelWriter(new XSSFWorkbook());
        return excelWriter.toInputStream();
    }

    @Override
    public InputStream getPatientBill(int year, Long userId) {
        ExcelWriter excelWriter = new ExcelWriter(new XSSFWorkbook());
        statisticsService.getPatients(year, userId)
                .forEach((key, value) -> excelWriter.register(key + "患病花名" + year, new PatientsWriter(), value));
        statisticsService.getRefractionPatients(year, userId)
                .forEach((key, value) -> excelWriter.register(key + "屈光不正花名" + year, new RefractionPatientsWriter(), value));
        return excelWriter.toInputStream();
    }
}
