package personal.sun.project.hospital.statistics.filter;

import personal.sun.project.hospital.entity.ChildInformation;

public class UnderFiveYearsOldFilter implements ClassificationRule {
    @Override
    public boolean judge(ChildInformation datum) {
        return false;
    }
}
