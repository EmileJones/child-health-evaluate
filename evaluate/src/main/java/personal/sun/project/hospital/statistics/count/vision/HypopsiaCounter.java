package personal.sun.project.hospital.statistics.count.vision;

import personal.sun.project.hospital.entity.ChildInformation;
import personal.sun.project.hospital.statistics.count.Counter;

import java.util.Collection;

/**
 * 视力底常
 */
public class HypopsiaCounter implements Counter {
    @Override
    public long count(Collection<ChildInformation> data) {
        return 0;
    }
}
