package personal.sun.project.hospital.statistics.count;

import personal.sun.project.hospital.entity.ChildInformation;

import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

public class GrowthRetardationCounter implements Counter {
    @Override
    public long count(List<ChildInformation> data) {
        AtomicLong num = new AtomicLong(0);
        data.forEach(datum -> {
            String ageHeight = datum.getInspectInfos().get(0).getAssessResult().getAgeHeight();
            if ("生长迟缓".equals(ageHeight) || "重度生长迟缓".equals(ageHeight))
                num.incrementAndGet();
        });
        return num.get();
    }
}
