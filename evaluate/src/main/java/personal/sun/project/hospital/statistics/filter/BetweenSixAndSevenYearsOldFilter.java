package personal.sun.project.hospital.statistics.filter;

import org.joda.time.DateTime;
import org.joda.time.Months;
import personal.sun.project.hospital.entity.inspect.ChildInformation;
import personal.sun.utils.IdentityUtil;

import java.util.Objects;

public class BetweenSixAndSevenYearsOldFilter implements ClassificationRule {
    private static final Integer SIX_YEARS_OLD_MONTH = 6 * 12;
    private static final Integer SEVEN_YEARS_OLD_MONTH = 7 * 12;

    @Override
    public boolean judge(ChildInformation datum) {
        Integer ageMonth = datum.getInspectInfos().get(0).getAgeMonth();
        if (Objects.isNull(ageMonth)) {
            DateTime inspectTime = new DateTime(datum.getInspectInfos().get(0).getInspectTime());
            DateTime birthday = new DateTime(IdentityUtil.getBirthday(datum.getIdentity()));
            Months months = Months.monthsBetween(birthday, inspectTime);
            ageMonth = months.getMonths();
        }
        return ageMonth < SEVEN_YEARS_OLD_MONTH && ageMonth >= SIX_YEARS_OLD_MONTH;
    }
}
