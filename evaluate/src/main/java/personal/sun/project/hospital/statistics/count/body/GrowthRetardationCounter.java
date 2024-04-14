package personal.sun.project.hospital.statistics.count.body;

import personal.sun.project.hospital.entity.inspect.ChildInformation;
import personal.sun.project.hospital.statistics.count.Counter;

import java.util.Collection;
import java.util.concurrent.atomic.AtomicLong;

public class GrowthRetardationCounter implements Counter {
    @Override
    public long count(Collection<ChildInformation> data) {
        AtomicLong num = new AtomicLong(0);
        data.forEach(datum -> {
            String ageHeight = datum.getInspectInfos().get(0).getAssessResult().getAgeHeight();
            if ("生长迟缓".equals(ageHeight) || "重度生长迟缓".equals(ageHeight))
                num.incrementAndGet();
        });
        return num.get();
    }
}
