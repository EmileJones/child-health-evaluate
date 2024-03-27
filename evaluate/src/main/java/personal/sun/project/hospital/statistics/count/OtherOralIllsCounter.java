package personal.sun.project.hospital.statistics.count;

import personal.sun.project.hospital.entity.ChildInformation;

import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;

/**
 * 其他口腔病
 */
public class OtherOralIllsCounter implements Counter {
    @Override
    public long count(List<ChildInformation> data) {
        AtomicLong num = new AtomicLong(0);
        data.forEach(datum -> {
            Collection<String> oralIlls = datum.getInspectInfos().get(0).getOralIlls();
            if (Objects.nonNull(oralIlls) && !oralIlls.isEmpty())
                num.incrementAndGet();
        });
        return num.get();
    }
}
