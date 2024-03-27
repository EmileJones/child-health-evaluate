package personal.sun.project.hospital.statistics.count;

import personal.sun.project.hospital.entity.ChildInformation;

import java.util.List;


public interface Counter {
    long count(List<ChildInformation> data);
}
