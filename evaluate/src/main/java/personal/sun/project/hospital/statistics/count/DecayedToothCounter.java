package personal.sun.project.hospital.statistics.count;

import personal.sun.project.hospital.entity.ChildInformation;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;

/**
 * 龋齿统计
 */
public class DecayedToothCounter implements Counter{
    @Override
    public long count(List<ChildInformation> data) {
        AtomicLong num = new AtomicLong(0);
        data.forEach(datum -> {
            Integer decayedToothNum = datum.getInspectInfos().get(0).getDecayedToothNum();
            if (Objects.nonNull(decayedToothNum) && decayedToothNum > 0)
                num.incrementAndGet();
        });
        return num.get();
    }
}
