package personal.sun.project.hospital.statistics.filter;

import personal.sun.project.hospital.entity.AssessResult;
import personal.sun.project.hospital.entity.ChildInformation;
import personal.sun.project.hospital.entity.InspectInformation;
import personal.sun.project.hospital.statistics.ClassificationRule;
import personal.sun.project.hosptial.utils.DateUtil;

import java.util.Date;
import java.util.Objects;

public class PatientFilter implements ClassificationRule {
    @Override
    public boolean judge(ChildInformation datum) {
        InspectInformation inspectInfo = datum.getInspectInfos().get(0);
        if (DateUtil.getYear(inspectInfo.getInspectTime()) != DateUtil.getYear(new Date()))
            return false;

        if (Objects.nonNull(inspectInfo.getSpirit()) && !inspectInfo.getSpirit().isEmpty())
            return true;

        if (Objects.nonNull(inspectInfo.getOralIlls()) && !inspectInfo.getOralIlls().isEmpty())
            return true;

        AssessResult assessResult = inspectInfo.getAssessResult();
        if (Objects.isNull(assessResult))
            return false;

        if (Objects.nonNull(assessResult.getHeightWeight()) && (assessResult.getHeightWeight().contains("消瘦") || assessResult.getHeightWeight().contains("肥胖")))
            return true;

        if (Objects.nonNull(assessResult.getAgeHeight()) && assessResult.getAgeHeight().contains("生长迟缓"))
            return true;

        if (Objects.nonNull(assessResult.getAgeWeight()) && assessResult.getAgeWeight().contains("低体重"))
            return true;

        if (Objects.nonNull(inspectInfo.getOther()))
            return true;

        if (Objects.nonNull(assessResult.getHb()) && !"zc".equals(assessResult.getHb()))
            return true;

        return false;
    }

}
