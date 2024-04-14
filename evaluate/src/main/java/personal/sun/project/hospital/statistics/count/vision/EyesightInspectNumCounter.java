package personal.sun.project.hospital.statistics.count.vision;

import personal.sun.project.hospital.entity.inspect.ChildInformation;
import personal.sun.project.hospital.entity.inspect.InspectInformation;
import personal.sun.project.hospital.statistics.count.Counter;

import java.util.Collection;
import java.util.Objects;

public class EyesightInspectNumCounter implements Counter {
    @Override
    public long count(Collection<ChildInformation> data) {
        long num = 0;
        for (ChildInformation c : data) {
            InspectInformation inspectInformation = c.getInspectInfos().get(0);
            if (Objects.nonNull(inspectInformation.getNakedEyeVisionL()) || Objects.nonNull(inspectInformation.getNakedEyeVisionR()))
                num++;
        }
        return num;
    }
}
