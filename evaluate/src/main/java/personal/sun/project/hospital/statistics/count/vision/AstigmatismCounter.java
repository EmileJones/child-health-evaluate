package personal.sun.project.hospital.statistics.count.vision;

import personal.sun.project.hospital.entity.ChildInformation;
import personal.sun.project.hospital.statistics.count.Counter;

import java.util.Collection;

/**
 * 散光
 */
public class AstigmatismCounter implements Counter {
    @Override
    public long count(Collection<ChildInformation> data) {
        return 0;
    }
}
