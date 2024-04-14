package personal.sun.utils;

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
        if (!isIdentity(identity))
            throw new IllegalArgumentException("The length of identity char sequence not equals 18");
    }

    public static boolean isIdentity(String identity) {
        if (Objects.requireNonNull(identity).matches("\\d{17}[\\d|x|X]|\\d{15}"))
            return true;
        return false;
    }

    public static boolean nonIdentity(String identity) {
        return !isIdentity(identity);
    }

    public static String regulate(String identity) {
        identity = identity.strip();
        requireIdentity(identity);
        char lastChar = identity.charAt(identity.length() - 1);
        if (lastChar >= '0' && lastChar <= '9')
            return identity;

        lastChar = Character.toUpperCase(lastChar);
        return identity.substring(0, identity.length() - 1) + lastChar;
    }
}
