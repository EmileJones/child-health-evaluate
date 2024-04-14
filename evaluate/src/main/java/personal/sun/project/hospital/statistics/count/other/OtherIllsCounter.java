package personal.sun.project.hospital.statistics.count.other;

import personal.sun.project.hospital.entity.inspect.ChildInformation;
import personal.sun.project.hospital.statistics.count.Counter;

import java.util.Collection;
import java.util.Objects;

public class OtherIllsCounter implements Counter {
    @Override
    public long count(Collection<ChildInformation> data) {
        long num = 0;
        for (ChildInformation c : data) {
            Collection<String> other = c.getInspectInfos().get(0).getOther();
            if (Objects.nonNull(other) && !other.isEmpty() && !other.contains("未参加体检"))
                num++;
        }
        return num;
    }
}
