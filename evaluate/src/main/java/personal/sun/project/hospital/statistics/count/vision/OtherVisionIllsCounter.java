package personal.sun.project.hospital.statistics.count.vision;

import personal.sun.project.hospital.entity.ChildInformation;
import personal.sun.project.hospital.entity.InspectInformation;
import personal.sun.project.hospital.statistics.count.Counter;

import java.util.Collection;
import java.util.Collection;
import java.util.Objects;

public class OtherVisionIllsCounter implements Counter {
    @Override
    public long count(Collection<ChildInformation> data) {
        long num = 0;
        for (ChildInformation c : data) {
            InspectInformation inspectInformation = c.getInspectInfos().get(0);
            Collection<String> eyeSightIlls = inspectInformation.getEyeSightIlls();
            if (Objects.nonNull(eyeSightIlls) && !eyeSightIlls.isEmpty())
                num++;
        }
        return num;
    }
}
