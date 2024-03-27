package personal.sun.project.hospital.statistics.count;

import personal.sun.project.hospital.entity.ChildInformation;
import personal.sun.project.hospital.entity.InspectInformation;

import java.util.List;
import java.util.Objects;

public class RefractionInspectNumCounter implements Counter {
    @Override
    public long count(List<ChildInformation> data) {
        long num = 0;
        for (ChildInformation c : data) {
            InspectInformation inspectInformation = c.getInspectInfos().get(0);
            if (Objects.nonNull(inspectInformation.getSphL()) || Objects.nonNull(inspectInformation.getSphR())
                    || Objects.nonNull(inspectInformation.getAxisL()) || Objects.nonNull(inspectInformation.getAxisR())
                    || Objects.nonNull(inspectInformation.getCylL()) || Objects.nonNull(inspectInformation.getCylR()))
                num++;
        }
        return num;
    }
}
