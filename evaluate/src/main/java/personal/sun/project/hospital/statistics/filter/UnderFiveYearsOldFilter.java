package personal.sun.project.hospital.statistics.filter;

import org.joda.time.DateTime;
import org.joda.time.Months;
import personal.sun.project.hospital.entity.inspect.ChildInformation;
import personal.sun.utils.IdentityUtil;

import java.util.Objects;

public class UnderFiveYearsOldFilter implements ClassificationRule {
    private static final Integer FIVE_YEARS_OLD_MONTH = 5 * 12;

    @Override
    public boolean judge(ChildInformation datum) {
        Integer ageMonth = datum.getInspectInfos().get(0).getAgeMonth();
        if (Objects.isNull(ageMonth)) {
            DateTime inspectTime = new DateTime(datum.getInspectInfos().get(0).getInspectTime());
            DateTime birthday = new DateTime(IdentityUtil.getBirthday(datum.getIdentity()));
            Months months = Months.monthsBetween(birthday, inspectTime);
            ageMonth = months.getMonths();
        }
        return ageMonth < FIVE_YEARS_OLD_MONTH;
    }
}
