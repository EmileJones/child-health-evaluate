package personal.sun.project.hospital.statistics.filter;

import personal.sun.project.hospital.entity.AssessResult;
import personal.sun.project.hospital.entity.ChildInformation;
import personal.sun.project.hospital.entity.InspectInformation;
import personal.sun.project.hospital.statistics.ClassificationRule;
import personal.sun.project.hosptial.utils.DateUtil;

import java.util.Date;
import java.util.Objects;

public class RefractionFilter implements ClassificationRule {
    @Override
    public boolean judge(ChildInformation datum) {
        InspectInformation inspectInfo = datum.getInspectInfos().get(0);
        if (DateUtil.getYear(inspectInfo.getInspectTime()) != DateUtil.getYear(new Date()))
            return false;

        AssessResult assessResult = inspectInfo.getAssessResult();
        if (Objects.isNull(assessResult))
            return false;

        if (Objects.nonNull(assessResult.getRefraction()) &&
                !assessResult.getRefraction().isEmpty() &&
                !"zc".equals(assessResult.getRefraction().get(0)) &&
                !"未查".equals(assessResult.getRefraction().get(0)) &&
                !"数据不足".equals(assessResult.getRefraction().get(0)))
            return true;

        return false;
    }
}
