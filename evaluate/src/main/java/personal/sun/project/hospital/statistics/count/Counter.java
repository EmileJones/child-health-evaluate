package personal.sun.project.hospital.statistics.count;

import personal.sun.project.hospital.entity.ChildInformation;

import java.util.Collection;
import java.util.Collection;


public interface Counter {
    long count(Collection<ChildInformation> data);
}
