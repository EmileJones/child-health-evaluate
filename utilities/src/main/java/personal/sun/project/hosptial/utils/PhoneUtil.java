package personal.sun.project.hosptial.utils;

import java.util.Objects;

public class PhoneUtil {
    public static boolean isChinesePhoneNumber(String phone) {
        if (Objects.isNull(phone))
            return false;
        if (phone.length() != 11)
            return false;
        return true;
    }

    public static boolean nonChinesePhoneNumber(String phone) {
        return !isChinesePhoneNumber(phone);
    }
}
