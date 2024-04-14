package personal.sun.project.hospital.statistics.count.vision;

import personal.sun.project.hospital.entity.inspect.ChildInformation;
import personal.sun.project.hospital.statistics.count.Counter;

import java.util.Collection;
import java.util.Objects;

public class LongsightednessCounter implements Counter {
    @Override
    public long count(Collection<ChildInformation> data) {
        long num = 0;
        for (ChildInformation c : data) {
            Collection<String> refraction = c.getInspectInfos().get(0).getAssessResult().getRefraction();
            if (Objects.isNull(refraction))
                continue;
            for (String ill : refraction) {
                if (ill.contains("远视") && !ill.contains("远视储备不足")) {
                    num++;
                    break;
                }
            }
        }
        return num;
    }
}
