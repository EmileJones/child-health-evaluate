package personal.sun.project.hospital.statistics.count;

import personal.sun.project.hospital.entity.ChildInformation;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;

public class SpiritCounter implements Counter {
    @Override
    public long count(List<ChildInformation> data) {
        AtomicLong num = new AtomicLong(0);
        data.forEach(datum -> {
            List<String> spirit = datum.getInspectInfos().get(0).getSpirit();
            if (Objects.nonNull(spirit) && !spirit.isEmpty())
                num.incrementAndGet();
        });
        return num.get();
    }

}
