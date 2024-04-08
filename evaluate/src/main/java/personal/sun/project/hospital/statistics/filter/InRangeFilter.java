package personal.sun.project.hospital.statistics.filter;

import personal.sun.project.hospital.entity.inspect.ChildInformation;
import personal.sun.project.hospital.enumeration.InspectType;

public class InRangeFilter implements ClassificationRule {
    @Override
    public boolean judge(ChildInformation datum) {
        return InspectType.IN_RANGE.equals(datum.getInspectInfos().get(0).getInspectType());
    }
}
