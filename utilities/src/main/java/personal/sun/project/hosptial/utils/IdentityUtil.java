package personal.sun.project.hosptial.utils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Objects;

public class IdentityUtil {
    public static Date getBirthday(String identity) {
        requireIdentity(identity);
        String dataString = identity.substring(6, 14);
        SimpleDateFormat format = new SimpleDateFormat("yyyyMMdd");
        try {
            Date parse = format.parse(dataString);
            return parse;
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
    }

    public static void requireIdentity(String identity) {
        Objects.requireNonNull(identity);
        if (identity.length() != 18)
            throw new IllegalArgumentException("The length of identity char sequence not equals 18");
    }
}
