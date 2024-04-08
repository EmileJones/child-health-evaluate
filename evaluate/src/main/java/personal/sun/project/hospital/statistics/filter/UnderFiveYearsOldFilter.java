package personal.sun.project.hospital.statistics.filter;

import personal.sun.project.hospital.entity.inspect.ChildInformation;

import java.util.Objects;

public class UnderFiveYearsOldFilter implements ClassificationRule {
    private static final Integer FIVE_YEARS_OLD_MONTH = 5 * 12;

    @Override
    public boolean judge(ChildInformation datum) {
        if (Objects.isNull(datum.getInspectInfos().get(0).getAgeMonth()))
            return true;
        return datum.getInspectInfos().get(0).getAgeMonth() < FIVE_YEARS_OLD_MONTH;
    }
}
