package personal.sun.project.hospital.statistics.filter;

import personal.sun.project.hospital.entity.AssessResult;
import personal.sun.project.hospital.entity.ChildInformation;
import personal.sun.project.hospital.entity.InspectInformation;

import java.util.Objects;

public class RefractionFilter implements ClassificationRule {
    @Override
    public boolean judge(ChildInformation datum) {
        InspectInformation inspectInfo = datum.getInspectInfos().get(0);

        AssessResult assessResult = inspectInfo.getAssessResult();
        if (Objects.isNull(assessResult))
            return false;

        if (Objects.nonNull(assessResult.getRefraction()) &&
                !assessResult.getRefraction().isEmpty() &&
                !assessResult.getRefraction().contains("zc") &&
                !assessResult.getRefraction().contains("数据不足"))
            return true;

        return false;
    }
}
