package personal.sun.project.hospital.statistics.count.oral;

import personal.sun.project.hospital.entity.inspect.ChildInformation;
import personal.sun.project.hospital.statistics.count.Counter;

import java.util.Collection;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;

/**
 * 龋齿统计
 */
public class DecayedToothCounter implements Counter {
    @Override
    public long count(Collection<ChildInformation> data) {
        AtomicLong num = new AtomicLong(0);
        data.forEach(datum -> {
            Integer decayedToothNum = datum.getInspectInfos().get(0).getDecayedToothNum();
            if (Objects.nonNull(decayedToothNum) && decayedToothNum > 0)
                num.incrementAndGet();
        });
        return num.get();
    }
}
