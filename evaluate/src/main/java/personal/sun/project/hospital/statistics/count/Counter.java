package personal.sun.project.hospital.statistics.count;

import personal.sun.project.hospital.entity.inspect.ChildInformation;

import java.util.Collection;


public interface Counter {
    long count(Collection<ChildInformation> data);
}
