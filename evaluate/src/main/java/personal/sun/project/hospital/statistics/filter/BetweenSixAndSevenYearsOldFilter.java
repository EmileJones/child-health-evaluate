package personal.sun.project.hospital.statistics.filter;

import personal.sun.project.hospital.entity.inspect.ChildInformation;

import java.util.Objects;

public class BetweenSixAndSevenYearsOldFilter implements ClassificationRule {
    private static final Integer SIX_YEARS_OLD_MONTH = 6 * 12;
    private static final Integer SEVEN_YEARS_OLD_MONTH = 7 * 12;

    @Override
    public boolean judge(ChildInformation datum) {
        if (Objects.isNull(datum.getInspectInfos().get(0).getAgeMonth()))
            return true;
        return datum.getInspectInfos().get(0).getAgeMonth() < SEVEN_YEARS_OLD_MONTH &&
                datum.getInspectInfos().get(0).getAgeMonth() >= SIX_YEARS_OLD_MONTH;
    }
}
