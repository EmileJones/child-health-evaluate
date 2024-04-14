package personal.sun.project.hospital.statistics;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import personal.sun.project.hospital.entity.statistics.Statistics;
import personal.sun.project.hospital.service.IStatisticsFileService;
import personal.sun.project.hospital.service.IStatisticsService;
import personal.sun.project.hospital.statistics.sheetwriter.AllStatisticsWriter;
import personal.sun.project.hospital.statistics.sheetwriter.PatientsWriter;
import personal.sun.project.hospital.statistics.sheetwriter.RefractionPatientsWriter;
import personal.sun.project.hospital.statistics.sheetwriter.SchoolStatisticsWriter;
import personal.sun.project.hospital.thread.ThreadPool;

import java.io.InputStream;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.stream.Collectors;

/**
 * @author sunhongfei
 */
@Service
public class StatisticsFileService implements IStatisticsFileService {
    @Autowired
    private IStatisticsService statisticsService;

    @Override
    public Workbook getStatisticsFile(int year, Long userId) {
        ExcelWriter excelWriter = new ExcelWriter(new XSSFWorkbook());
        CopyOnWriteArrayList<Future<Boolean>> tasks = new CopyOnWriteArrayList<>();

        statisticsService.getStatisticsGroupByClass(year, userId)
                .stream()
                .collect(Collectors.groupingBy(Statistics::getSchool))
                .forEach((key, value) -> {
                    Future<Boolean> submit = ThreadPool.submit(() -> {
                        excelWriter.register(key + year, new SchoolStatisticsWriter(), value);
                        return true;
                    });
                    tasks.add(submit);
                });

        excelWriter.register("总计",
                new AllStatisticsWriter(),
                statisticsService.getStatisticsGroupBySchool(year, userId));

        try {
            for (Future<Boolean> task : tasks)
                task.get();
        } catch (InterruptedException | ExecutionException e) {
            throw new RuntimeException(e);
        }

        return excelWriter.getWorkbook();
    }

    @Override
    public Workbook getPatientBill(int year, Long userId) {
        ExcelWriter excelWriter = new ExcelWriter(new XSSFWorkbook());
        CopyOnWriteArrayList<Future<Boolean>> futures = new CopyOnWriteArrayList<>();
        statisticsService.getPatients(year, userId)
                .forEach((key, value) -> {
                    Future<Boolean> submit = ThreadPool.submit(() -> {
                        excelWriter.register(key + "患病花名" + year, new PatientsWriter(), value);
                        return true;
                    });
                    futures.add(submit);
                });
        statisticsService.getRefractionPatients(year, userId)
                .forEach((key, value) -> {
                    Future<Boolean> submit = ThreadPool.submit(() -> {
                        excelWriter.register(key + "屈光不正花名" + year, new RefractionPatientsWriter(), value);
                        return true;
                    });
                    futures.add(submit);
                });
        try {
            for (Future<Boolean> task : futures)
                task.get();
        } catch (InterruptedException | ExecutionException e) {
            throw new RuntimeException(e);
        }
        return excelWriter.getWorkbook();
    }
}
