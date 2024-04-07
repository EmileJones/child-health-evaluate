package personal.sun.project.hospital.statistics.count.body;

import personal.sun.project.hospital.entity.ChildInformation;
import personal.sun.project.hospital.statistics.count.Counter;

import java.util.Collection;
import java.util.Collection;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;

public class InspectCounter implements Counter {
    @Override
    public long count(Collection<ChildInformation> data) {
        AtomicLong num = new AtomicLong(0);
        data.forEach(datum -> {
            Collection<String> other = datum.getInspectInfos().get(0).getOther();
            if (Objects.isNull(other) || other.size() != 1 || !other.contains("未参加体检"))
                num.incrementAndGet();
        });
        return num.get();
    }
}
