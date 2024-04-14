package personal.sun.project.hospital.statistics.filter;

import org.joda.time.DateTime;
import org.joda.time.Months;
import personal.sun.project.hospital.entity.inspect.ChildInformation;
import personal.sun.utils.DateUtil;
import personal.sun.utils.IdentityUtil;

public class BetweenSixAndSevenYearsOldFilter implements ClassificationRule {
    private static final Integer SIX_YEARS_OLD_MONTH = 6 * 12;
    private static final Integer SEVEN_YEARS_OLD_MONTH = 7 * 12;

    @Override
    public boolean judge(ChildInformation datum) {
        DateTime inspectTime = DateTime.parse(DateUtil.getYear(datum.getInspectInfos().get(0).getInspectTime()) + "-08-31");
        DateTime birthday = new DateTime(IdentityUtil.getBirthday(datum.getIdentity()));
        Months months = Months.monthsBetween(birthday, inspectTime);
        Integer ageMonth = months.getMonths();
        return ageMonth < SEVEN_YEARS_OLD_MONTH && ageMonth >= SIX_YEARS_OLD_MONTH;
    }
}
