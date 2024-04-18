package personal.sun.project.hospital.statistics.filter;

import personal.sun.project.hospital.entity.inspect.AssessResult;
import personal.sun.project.hospital.entity.inspect.ChildInformation;
import personal.sun.project.hospital.entity.inspect.InspectInformation;

import java.util.Collection;
import java.util.Objects;

public class RefractionFilter implements ClassificationRule {
    @Override
    public boolean judge(ChildInformation datum) {
        InspectInformation inspectInfo = datum.getInspectInfos().get(0);

        Collection<String> eyeSightIlls = inspectInfo.getEyeSightIlls();
        if (Objects.nonNull(eyeSightIlls) && !eyeSightIlls.isEmpty())
            return true;

        AssessResult assessResult = inspectInfo.getAssessResult();
        if (Objects.isNull(assessResult) || Objects.isNull(assessResult.getRefraction()) || assessResult.getRefraction().isEmpty())
            return false;

        Collection<String> refraction = assessResult.getRefraction();

        if (refraction.size() > 1)
            return true;

        String first = refraction.iterator().next();

        if ("zc".equals(first) || first.contains("远视储备不足"))
            return false;

        return true;
    }
}
