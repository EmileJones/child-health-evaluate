package personal.sun.project.hospital.statistics.count.vision;

import personal.sun.project.hospital.entity.inspect.AssessResult;
import personal.sun.project.hospital.entity.inspect.ChildInformation;
import personal.sun.project.hospital.entity.inspect.InspectInformation;
import personal.sun.project.hospital.statistics.count.Counter;

import java.util.Collection;
import java.util.Objects;

public class OtherVisionIllsCounter implements Counter {
    @Override
    public long count(Collection<ChildInformation> data) {
        long num = 0;
        for (ChildInformation c : data) {
            InspectInformation inspectInformation = c.getInspectInfos().get(0);
            Collection<String> eyeSightIlls = inspectInformation.getEyeSightIlls();
            if (Objects.nonNull(eyeSightIlls) && !eyeSightIlls.isEmpty()) {
                num++;
                continue;
            }

            AssessResult assessResult = inspectInformation.getAssessResult();
            Collection<String> eyesight = assessResult.getEyesight();
            if (Objects.nonNull(eyesight) && eyesight.contains("数据不足")) {
                num++;
                continue;
            }
            Collection<String> refraction = assessResult.getRefraction();
            if (Objects.nonNull(refraction) && (refraction.contains("数据不足") || refraction.contains("不读数")))
                num++;
        }
        return num;
    }
}
