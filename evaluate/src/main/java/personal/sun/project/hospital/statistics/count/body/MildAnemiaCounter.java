package personal.sun.project.hospital.statistics.count.body;

import personal.sun.project.hospital.entity.inspect.ChildInformation;
import personal.sun.project.hospital.statistics.count.Counter;

import java.util.Collection;
import java.util.concurrent.atomic.AtomicLong;

public class MildAnemiaCounter implements Counter {
    @Override
    public long count(Collection<ChildInformation> data) {
        AtomicLong num = new AtomicLong(0);
        data.forEach(datum -> {
            String hb = datum.getInspectInfos().get(0).getAssessResult().getHb();
            if ("轻度贫血".equals(hb))
                num.incrementAndGet();
        });
        return num.get();
    }

}
