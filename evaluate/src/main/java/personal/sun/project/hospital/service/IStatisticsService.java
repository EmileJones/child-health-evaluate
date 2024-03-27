package personal.sun.project.hospital.service;

import personal.sun.project.hospital.entity.Patient;
import personal.sun.project.hospital.entity.RefractionPatient;
import personal.sun.project.hospital.entity.BodyStatusStatistics;

import java.util.Collection;
import java.util.Map;

public interface IStatisticsService {
    /**
     * 获取当年的统计信息
     *
     * @return 统计结果，key是学校，value是班级与统计信息
     */
    Map<String, Map<String, BodyStatusStatistics>> getStatisticsGroupByClass(int year, Long userId);

    /**
     * 获取当年的统计信息
     *
     * @return 统计结果，key是学校，value是统计信息
     */
    Map<String, BodyStatusStatistics> getStatisticsGroupBySchool(int year, Long userId);

    /**
     * 获取当年的患病登记表
     *
     * @return 患病人数，key是学校，value是患病人员信息
     */
    Map<String, Collection<Patient>> getPatients(int year, Long userId);

    /**
     * 获取当年的屈光不正孩童信息
     *
     * @return 患病人数，key是学校，value是屈光不正人员信息
     */
    Map<String, Collection<RefractionPatient>> getRefractionPatients(int year, Long userId);
}
