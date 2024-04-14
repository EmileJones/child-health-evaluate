package personal.sun.project.hospital.statistics;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import personal.sun.project.hospital.entity.inspect.ChildInformation;
import personal.sun.project.hospital.entity.patient.Patient;
import personal.sun.project.hospital.entity.patient.RefractionPatient;
import personal.sun.project.hospital.entity.statistics.Statistics;
import personal.sun.project.hospital.service.IChildrenDBService;
import personal.sun.project.hospital.service.IStatisticsService;
import personal.sun.project.hospital.statistics.filter.*;
import personal.sun.project.hospital.thread.ThreadPool;

import java.util.Collection;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.stream.Collectors;

@Service
public class StatisticsService implements IStatisticsService {
    @Autowired
    private IChildrenDBService db;
    @Autowired
    private PatientsMath patientsMath;

    @Autowired
    private StatisticsMath statisticsMath;

    @Override
    public Collection<Statistics> getStatisticsGroupByClass(int year, Long userId) {
        return db.getAllDataOfChildrenByYear(year, userId).stream()
                .collect(Collectors.groupingBy(childInformation -> childInformation.getInspectInfos().get(0).getSchoolName()))
                .entrySet().stream()
                .map(schoolEntry -> Map.entry(
                        schoolEntry.getKey(),
                        schoolEntry.getValue().stream().
                                collect(Collectors.groupingBy(childInformation -> childInformation.getInspectInfos().get(0).getClassName())))
                )
                .filter(schoolEntry -> !"入托".equals(schoolEntry.getKey()))
                .flatMap(
                        schoolEntry -> schoolEntry.getValue().entrySet().stream()
                                .map(
                                        classEntry -> statistic(year, schoolEntry.getKey(), classEntry.getKey(), classEntry.getValue())
                                )
                )
                .collect(Collectors.toSet());
    }

    @Override
    public Collection<Statistics> getStatisticsGroupBySchool(int year, Long userId) {
        return db.getAllDataOfChildrenByYear(year, userId).stream()
                .collect(Collectors.groupingBy(childInformation -> childInformation.getInspectInfos().get(0).getSchoolName()))
                .entrySet().stream()
                .map(entry -> Objects.requireNonNull(statistic(year, entry.getKey(), null, entry.getValue())))
                .collect(Collectors.toSet());
    }

    @Override
    public Map<String, Collection<Patient>> getPatients(int year, Long userId) {
        return db.getAllDataOfChildrenByYear(year, userId)
                .stream()
                .collect(Collectors.groupingBy(child -> Objects.requireNonNull(child.getInspectInfos().get(0).getSchoolName())))
                .values()
                .stream()
                .map(patientsMath::getPatients)
                .filter(patients -> !patients.isEmpty())
                .collect(Collectors.toMap(patients -> patients.iterator().next().getSchoolName(), patients -> patients));
    }

    @Override
    public Map<String, Collection<RefractionPatient>> getRefractionPatients(int year, Long userId) {
        return db.getAllDataOfChildrenByYear(year, userId)
                .stream()
                .collect(Collectors.groupingBy(child -> Objects.requireNonNull(child.getInspectInfos().get(0).getSchoolName())))
                .values()
                .stream()
                .map(patientsMath::getRefractionPatients)
                .filter(patients -> !patients.isEmpty())
                .collect(Collectors.toMap(refractionPatients -> refractionPatients.iterator().next().getSchoolName(), refractionPatients -> refractionPatients));
    }


    private Statistics statistic(int year, String school, String clazz, Collection<ChildInformation> data) {
        Statistics statistics = new Statistics();
        statistics.setYear(year);
        statistics.setSchool(school);
        statistics.setClazz(clazz);
        ClassificationRule underSevenYearsOldFilter = new UnderSevenYearsOldFilter();
        ClassificationRule inRangeFilter = new InRangeFilter();
        ClassificationRule underFiveYearsOldFilter = new UnderFiveYearsOldFilter();
        Future<Boolean> submit1 = ThreadPool.submit(() -> {
            statistics.setUnderSevenYearsOldBodyStatistics(
                    statisticsMath.gatherBodyStatusStatistics(
                            data.stream().filter(datum -> underSevenYearsOldFilter.judge(datum) && inRangeFilter.judge(datum)).collect(Collectors.toList())
                    )
            );
            return true;
        });
        Future<Boolean> submit2 = ThreadPool.submit(() -> {
            statistics.setUnderFiveYearsOldBodyStatistics(
                    statisticsMath.gatherBodyStatusStatistics(
                            data.stream().filter(datum -> underFiveYearsOldFilter.judge(datum) && inRangeFilter.judge(datum)).collect(Collectors.toList())
                    )
            );
            return true;
        });
        Future<Boolean> submit3 = ThreadPool.submit(() -> {
            statistics.setOralStatusStatistics(
                    statisticsMath.gatherOralStatusStatistics(
                            data.stream().filter(datum -> underSevenYearsOldFilter.judge(datum) && inRangeFilter.judge(datum)).collect(Collectors.toList())
                    )
            );
            return true;
        });
        Future<Boolean> submit4 = ThreadPool.submit(() -> {
            statistics.setSpiritStatusStatistics(
                    statisticsMath.gatherAbnormalSpiritStatistics(
                            data.stream().filter(datum -> underSevenYearsOldFilter.judge(datum) && inRangeFilter.judge(datum)).collect(Collectors.toList())
                    )
            );
            return true;
        });
        Future<Boolean> submit5 = ThreadPool.submit(() -> {
            statistics.setUnderSevenYearsOldVisionStatusStatistics(
                    statisticsMath.gatherVisionStatusStatistics(
                            data.stream().filter(underSevenYearsOldFilter::judge).collect(Collectors.toList())
                    )
            );
            return true;
        });
        Future<Boolean> submit6 = ThreadPool.submit(() -> {
            statistics.setBetweenSixAndSevenYearsOldVisionStatusStatistics(
                    statisticsMath.gatherVisionStatusStatistics(
                            data.stream().filter(new BetweenSixAndSevenYearsOldFilter()::judge).collect(Collectors.toList())
                    )
            );
            return true;
        });
        Future<Boolean> submit7 = ThreadPool.submit(() -> {
            statistics.setOtherIllsStatistics(
                    statisticsMath.gatherOtherIllsStatistics(
                            data.stream().filter(underSevenYearsOldFilter::judge).collect(Collectors.toList())
                    )
            );
            return true;
        });

        try {
            boolean b = submit7.get() && submit6.get() && submit5.get() && submit4.get() && submit3.get() && submit2.get() && submit1.get();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        }
        return statistics;
    }
}
