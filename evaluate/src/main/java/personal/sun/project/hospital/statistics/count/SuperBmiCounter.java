package personal.sun.project.hospital.statistics.count;

import personal.sun.project.hospital.entity.ChildInformation;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;

public class SuperBmiCounter implements Counter {

    @Override
    public long count(List<ChildInformation> data) {
        AtomicLong num = new AtomicLong(0);
        data.forEach(datum -> {
            String heightWeight = datum.getInspectInfos().get(0).getAssessResult().getHeightWeight();
            if (Objects.nonNull(heightWeight) && heightWeight.contains("超重"))
                num.getAndIncrement();
        });
        return num.get();
    }

}
