package personal.sun.project.hospital.statistics.count.body;

import personal.sun.project.hospital.entity.ChildInformation;
import personal.sun.project.hospital.statistics.count.Counter;

import java.util.Collection;
import java.util.Collection;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;

public class SpiritCounter implements Counter {
    @Override
    public long count(Collection<ChildInformation> data) {
        AtomicLong num = new AtomicLong(0);
        data.forEach(datum -> {
            Collection<String> spirit = datum.getInspectInfos().get(0).getSpirit();
            if (Objects.nonNull(spirit) && !spirit.isEmpty())
                num.incrementAndGet();
        });
        return num.get();
    }

}
