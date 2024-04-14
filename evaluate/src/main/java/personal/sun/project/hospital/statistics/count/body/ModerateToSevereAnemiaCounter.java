package personal.sun.project.hospital.statistics.count.body;

import personal.sun.project.hospital.entity.inspect.ChildInformation;
import personal.sun.project.hospital.statistics.count.Counter;

import java.util.Collection;
import java.util.concurrent.atomic.AtomicLong;

public class ModerateToSevereAnemiaCounter implements Counter {
    @Override
    public long count(Collection<ChildInformation> data) {
        AtomicLong num = new AtomicLong(0);
        data.forEach(datum -> {
            String hb = datum.getInspectInfos().get(0).getAssessResult().getHb();
            if ("中度贫血".equals(hb) || "重度贫血".equals(hb) || "极重度贫血".equals(hb))
                num.incrementAndGet();
        });
        return num.get();
    }

}
