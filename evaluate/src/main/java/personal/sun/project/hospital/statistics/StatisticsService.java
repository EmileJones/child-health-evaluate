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
import personal.sun.utils.DateUtil;

import java.io.InputStream;
import java.util.List;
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
    public InputStream getStatisticsFile(int year, Long userId) {
        return null;
    }

    @Override
    public InputStream getPatientBill(int year, Long userId) {
        ExcelWriter excelWriter = new ExcelWriter(new XSSFWorkbook());
        List<ChildInformation> allDataOfChildrenByYear = db.getAllDataOfChildrenByYear(year, userId);
        allDataOfChildrenByYear.stream()
                .filter(patientFilter::judge)
                .collect(Collectors.groupingBy(childInformation -> childInformation.getInspectInfos().get(0).getSchoolName()))
                .forEach((key, value) -> {
                    int y = DateUtil.getYear(value.get(0).getInspectInfos().get(0).getInspectTime());
                    excelWriter.register(key + "患病花名" + y, new PatientWriter(), value);
                });
        allDataOfChildrenByYear.stream()
                .filter(refractionFilter::judge)
                .collect(Collectors.groupingBy(childInformation -> childInformation.getInspectInfos().get(0).getSchoolName()))
                .forEach((key, value) -> {
                    int y = DateUtil.getYear(value.get(0).getInspectInfos().get(0).getInspectTime());
                    excelWriter.register(key + "屈光不正花名" + y, new RefractionWriter(), value);
                });
        return excelWriter.convertToExcel();
    }
}
