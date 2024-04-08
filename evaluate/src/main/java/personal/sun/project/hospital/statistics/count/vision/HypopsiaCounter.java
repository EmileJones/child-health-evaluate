package personal.sun.project.hospital.statistics.count.vision;

import personal.sun.project.hospital.entity.inspect.ChildInformation;
import personal.sun.project.hospital.statistics.count.Counter;

import java.util.Collection;
import java.util.Objects;

/**
 * 视力底常
 */
public class HypopsiaCounter implements Counter {
    @Override
    public long count(Collection<ChildInformation> data) {
        long num = 0;
        for (ChildInformation c : data) {
            Collection<String> eyesight = c.getInspectInfos().get(0).getAssessResult().getEyesight();
            if (Objects.isNull(eyesight))
                continue;
            for (String ill : eyesight) {
                if (ill.contains("视力低常")) {
                    num++;
                    break;
                }
            }
        }
        return num;
    }
}
