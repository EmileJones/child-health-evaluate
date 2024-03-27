package personal.sun.project.hospital.statistics;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import personal.sun.project.hospital.entity.ChildInformation;
import personal.sun.project.hospital.entity.Patient;
import personal.sun.project.hospital.entity.RefractionPatient;
import personal.sun.project.hospital.entity.BodyStatusStatistics;
import personal.sun.project.hospital.service.IChildrenDBService;
import personal.sun.project.hospital.service.IStatisticsService;
import personal.sun.project.hospital.statistics.count.*;
import personal.sun.project.hospital.statistics.filter.PatientFilter;
import personal.sun.project.hospital.statistics.filter.RefractionFilter;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class StatisticsService implements IStatisticsService {
    @Autowired
    private IChildrenDBService db;
    @Autowired
    private PatientsMath patientsMath;

    @Override
    public Map<String, Map<String, BodyStatusStatistics>> getStatisticsGroupByClass(int year, Long userId) {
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
                                                Objects.requireNonNull(statistic(classEntry.getValue()))
                                        )
                                ).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue))
                        )
                )
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
    }

    @Override
    public Map<String, BodyStatusStatistics> getStatisticsGroupBySchool(int year, Long userId) {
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


    private BodyStatusStatistics statistic(Collection<ChildInformation> data) {
        return null;
    }
}
