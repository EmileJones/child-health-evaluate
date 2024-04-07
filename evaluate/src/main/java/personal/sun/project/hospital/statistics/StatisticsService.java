package personal.sun.project.hospital.statistics;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import personal.sun.project.hospital.entity.*;
import personal.sun.project.hospital.service.IChildrenDBService;
import personal.sun.project.hospital.service.IStatisticsService;
import personal.sun.project.hospital.statistics.filter.UnderFiveYearsOldFilter;
import personal.sun.project.hospital.statistics.filter.UnderSevenYearsOldFilter;

import java.util.Collection;
import java.util.Map;
import java.util.Objects;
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
    public Map<String, Map<String, Statistics>> getStatisticsGroupByClass(int year, Long userId) {
        return db.getAllDataOfChildrenByYear(year, userId).stream()
                .collect(Collectors.groupingBy(childInformation -> childInformation.getInspectInfos().get(0).getSchoolName()))
                .entrySet().stream()
                .map(schoolEntry -> Map.entry(
                        schoolEntry.getKey(),
                        schoolEntry.getValue().stream().
                                collect(Collectors.groupingBy(childInformation -> childInformation.getInspectInfos().get(0).getClassName())))
                )
                .map(schoolEntry ->
                        Map.entry(
                                schoolEntry.getKey(),
                                schoolEntry.getValue().entrySet().stream().map(classEntry -> Map.entry(
                                                classEntry.getKey(),
                                                statistic(classEntry.getValue())
                                        )
                                ).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue))
                        )
                )
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
    }

    @Override
    public Map<String, Statistics> getStatisticsGroupBySchool(int year, Long userId) {
        return db.getAllDataOfChildrenByYear(year, userId).stream()
                .collect(Collectors.groupingBy(childInformation -> childInformation.getInspectInfos().get(0).getSchoolName()))
                .entrySet().stream()
                .map(entry -> Map.entry(entry.getKey(), Objects.requireNonNull(statistic(entry.getValue()))))
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
    }

    @Override
    public Map<String, Collection<Patient>> getPatients(int year, Long userId) {
        return db.getAllDataOfChildrenByYear(year, userId)
                .stream()
                .collect(Collectors.groupingBy(child -> Objects.requireNonNull(child.getInspectInfos().get(0).getSchoolName())))
                .values()
                .stream()
                .map(patientsMath::getPatients)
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
                .collect(Collectors.toMap(refractionPatients -> refractionPatients.iterator().next().getSchoolName(), refractionPatients -> refractionPatients));
    }


    private Statistics statistic(Collection<ChildInformation> data) {
        Statistics statistics = new Statistics();
        statistics.setUnderSevenYearsOldBodyStatistics(
                statisticsMath.gatherBodyStatusStatistics(
                        data.stream().filter(new UnderSevenYearsOldFilter()::judge).collect(Collectors.toList())
                )
        );
        statistics.setUnderFiveYearsOldBodyStatistics(
                statisticsMath.gatherBodyStatusStatistics(
                        data.stream().filter(new UnderFiveYearsOldFilter()::judge).collect(Collectors.toList())
                )
        );
        statistics.setOralStatusStatistics(
                statisticsMath.gatherOralStatusStatistics(
                        data.stream().filter(new UnderSevenYearsOldFilter()::judge).collect(Collectors.toList())
                )
        );
        statistics.setSpiritStatusStatistics(
                statisticsMath.gatherAbnormalSpiritStatistics(
                        data.stream().filter(new UnderSevenYearsOldFilter()::judge).collect(Collectors.toList())
                )
        );
        statistics.setUnderSevenYearsOldVisionStatusStatistics(
                statisticsMath.gatherVisionStatusStatistics(
                        data.stream().filter(new UnderSevenYearsOldFilter()::judge).collect(Collectors.toList())
                )
        );
        statistics.setUnderFiveYearsOldVisionStatusStatistics(
                statisticsMath.gatherVisionStatusStatistics(
                        data.stream().filter(new UnderFiveYearsOldFilter()::judge).collect(Collectors.toList())
                )
        );
        return statistics;
    }
}
