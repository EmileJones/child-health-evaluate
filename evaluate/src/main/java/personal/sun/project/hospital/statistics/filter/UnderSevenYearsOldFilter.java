package personal.sun.project.hospital.statistics.filter;

import personal.sun.project.hospital.entity.ChildInformation;

public class UnderSevenYearsOldFilter implements ClassificationRule {
    @Override
    public boolean judge(ChildInformation datum) {
        return false;
    }
}
