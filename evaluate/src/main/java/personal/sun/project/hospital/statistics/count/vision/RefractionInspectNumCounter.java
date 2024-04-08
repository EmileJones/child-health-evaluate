package personal.sun.project.hospital.statistics.count.vision;

import personal.sun.project.hospital.entity.inspect.ChildInformation;
import personal.sun.project.hospital.entity.inspect.InspectInformation;
import personal.sun.project.hospital.statistics.count.Counter;

import java.util.Collection;
import java.util.Objects;

public class RefractionInspectNumCounter implements Counter {
    @Override
    public long count(Collection<ChildInformation> data) {
        long num = 0;
        for (ChildInformation c : data) {
            InspectInformation inspectInformation = c.getInspectInfos().get(0);
            Collection<String> eyeSightIlls = inspectInformation.getEyeSightIlls();
            if (Objects.nonNull(eyeSightIlls) && eyeSightIlls.contains("不读数")) {
                num++;
                continue;
            }
            if (Objects.nonNull(inspectInformation.getSphL()) || Objects.nonNull(inspectInformation.getSphR())
                    || Objects.nonNull(inspectInformation.getAxisL()) || Objects.nonNull(inspectInformation.getAxisR())
                    || Objects.nonNull(inspectInformation.getCylL()) || Objects.nonNull(inspectInformation.getCylR()))
                num++;
        }
        return num;
    }
}
