package personal.sun.project.hospital.statistics.count;

import personal.sun.project.hospital.entity.ChildInformation;
import personal.sun.project.hospital.entity.InspectInformation;

import java.util.List;
import java.util.Objects;

public class EyesightInspectNumCounter implements Counter {
    @Override
    public long count(List<ChildInformation> data) {
        long num = 0;
        for (ChildInformation c : data) {
            InspectInformation inspectInformation = c.getInspectInfos().get(0);
            if (Objects.nonNull(inspectInformation.getNakedEyeVisionL()) || Objects.nonNull(inspectInformation.getNakedEyeVisionR()))
                num++;
        }
        return num;
    }
}
