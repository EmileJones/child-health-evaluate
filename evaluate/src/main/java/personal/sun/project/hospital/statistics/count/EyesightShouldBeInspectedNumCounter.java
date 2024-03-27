package personal.sun.project.hospital.statistics.count;

import personal.sun.project.hospital.entity.ChildInformation;

import java.util.List;

public class EyesightShouldBeInspectedNumCounter implements Counter{
    @Override
    public long count(List<ChildInformation> data) {
        return data.size();
    }
}
