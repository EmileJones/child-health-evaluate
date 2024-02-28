package personal.sun.project.hosptial.utils;

import org.joda.time.DateTime;
import org.joda.time.format.DateTimeFormat;

import java.util.Date;
import java.util.Objects;

public class DateUtil {
    public static Date truncateMoon(Date date) {
        DateTime dateTime = new DateTime(date);
        int year = dateTime.getYear();
        DateTime result = new DateTime(year, 1, 1, 0, 0);
        return result.toDate();
    }

    public static Date truncateDate(Date date) {
        DateTime dateTime = new DateTime(date);
        int year = dateTime.getYear();
        int month = dateTime.getMonthOfYear();
        DateTime result = new DateTime(year, month, 1, 0, 0);
        return result.toDate();
    }

    public static int getYear(Date date) {
        DateTime dateTime = new DateTime(date);
        return dateTime.getYear();
    }

    public static Date parse(String dateStr) {
        if (Objects.isNull(dateStr))
            return null;
        if (dateStr.matches("(\\d{4})/(0[1-9]|1[0-2])/(0[1-9]|[12][0-9]|3[01])"))
            return DateTimeFormat.forPattern("yyyy/MM/dd").parseDateTime(dateStr).toDate();
        else if (dateStr.matches("(\\d{4})-(0[1-9]|1[0-2])-(0[1-9]|[12][0-9]|3[01])"))
            return DateTimeFormat.forPattern("yyyy-MM-dd").parseDateTime(dateStr).toDate();
        else if (dateStr.matches("(\\d{4}).(0[1-9]|1[0-2]).(0[1-9]|[12][0-9]|3[01])"))
            return DateTimeFormat.forPattern("yyyy.MM.dd").parseDateTime(dateStr).toDate();
        return null;
    }

    public static String format(Date date){
        DateTime dateTime = new DateTime(Objects.requireNonNull(date));
        return dateTime.toString("yyyy-MM-dd");
    }
}
