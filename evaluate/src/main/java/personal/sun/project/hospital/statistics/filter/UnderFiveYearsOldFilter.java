package personal.sun.project.hospital.statistics.filter;

import org.joda.time.DateTime;
import org.joda.time.Months;
import personal.sun.project.hospital.entity.inspect.ChildInformation;
import personal.sun.utils.DateUtil;
import personal.sun.utils.IdentityUtil;

public class UnderFiveYearsOldFilter implements ClassificationRule {
    private static final Integer FIVE_YEARS_OLD_MONTH = 5 * 12;

    @Override
    public boolean judge(ChildInformation datum) {
        DateTime inspectTime = DateTime.parse(DateUtil.getYear(datum.getInspectInfos().get(0).getInspectTime()) + "-08-31");
        DateTime birthday = new DateTime(IdentityUtil.getBirthday(datum.getIdentity()));
        Months months = Months.monthsBetween(birthday, inspectTime);
        return months.getMonths() < FIVE_YEARS_OLD_MONTH;
    }
}
