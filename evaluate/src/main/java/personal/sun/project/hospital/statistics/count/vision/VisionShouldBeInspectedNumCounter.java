package personal.sun.project.hospital.statistics.count.vision;

import personal.sun.project.hospital.entity.inspect.ChildInformation;
import personal.sun.project.hospital.statistics.count.Counter;

import java.util.Collection;

public class VisionShouldBeInspectedNumCounter implements Counter {
    @Override
    public long count(Collection<ChildInformation> data) {
        return data.size();
    }
}
