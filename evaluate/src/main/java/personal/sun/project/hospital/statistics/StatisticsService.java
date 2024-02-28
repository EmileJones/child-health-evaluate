package personal.sun.project.hospital.statistics;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import personal.sun.project.hospital.entity.ChildInformation;
import personal.sun.project.hospital.service.IChildrenDBService;
import personal.sun.project.hospital.service.IStatisticsService;
import personal.sun.project.hospital.statistics.filter.PatientFilter;
import personal.sun.project.hospital.statistics.filter.RefractionFilter;
import personal.sun.project.hospital.statistics.sheetwriter.PatientWriter;
import personal.sun.project.hospital.statistics.sheetwriter.RefractionWriter;
import personal.sun.project.hosptial.utils.DateUtil;

import java.io.InputStream;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @author sunhongfei
 */
@Service
public class StatisticsService implements IStatisticsService {
    @Autowired
    private IChildrenDBService db;

    private PatientFilter patientFilter = new PatientFilter();

    private RefractionFilter refractionFilter = new RefractionFilter();

    @Override
    public InputStream getStatisticsFile(Long userId) {
        return null;
    }

    @Override
    public InputStream getPatientBill(Long userId) {
        ExcelWriter excelWriter = new ExcelWriter(new XSSFWorkbook());
        List<ChildInformation> allDataOfChildrenByYear = db.getAllDataOfChildrenByYear(DateUtil.getYear(new Date()), userId);
        allDataOfChildrenByYear.stream()
                .filter(patientFilter::judge)
                .collect(Collectors.groupingBy(childInformation -> childInformation.getInspectInfos().get(0).getSchoolName()))
                .forEach((key, value) -> {
                    excelWriter.register(key + "患病花名", new PatientWriter(), value);
                });
        allDataOfChildrenByYear.stream()
                .filter(refractionFilter::judge)
                .collect(Collectors.groupingBy(childInformation -> childInformation.getInspectInfos().get(0).getSchoolName()))
                .forEach((key, value) -> {
                    excelWriter.register(key + "屈光不正花名", new RefractionWriter(), value);
                });
        return excelWriter.convertToExcel();
    }
}
