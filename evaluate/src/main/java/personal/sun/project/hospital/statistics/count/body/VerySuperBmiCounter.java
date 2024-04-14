package personal.sun.project.hospital.statistics.count.body;

import personal.sun.project.hospital.entity.inspect.ChildInformation;
import personal.sun.project.hospital.statistics.count.Counter;

import java.util.Collection;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;

public class VerySuperBmiCounter implements Counter {
    @Override
    public long count(Collection<ChildInformation> data) {
        AtomicLong num = new AtomicLong(0);
        data.forEach(datum -> {
            String heightWeight = datum.getInspectInfos().get(0).getAssessResult().getHeightWeight();
            if (Objects.nonNull(heightWeight) && heightWeight.contains("肥胖"))
                num.incrementAndGet();
        });
        return num.get();
    }

}
