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

    public static boolean isIdentity(String id) {
        // 身份证号码长度应该为18位
        if (id == null || id.length() != 18) {
            return false;
        }

        // 系数
        int[] factors = {7, 9, 10, 5, 8, 4, 2, 1, 6, 3, 7, 9, 10, 5, 8, 4, 2};
        // 余数对应的最后一位身份证号码
        char[] lastDigits = {'1', '0', 'X', '9', '8', '7', '6', '5', '4', '3', '2'};

        // 计算加权和
        int sum = 0;
        for (int i = 0; i < 17; i++) {
            char c = id.charAt(i);
            if (!Character.isDigit(c)) {
                return false;
            }
            int digit = c - '0';
            sum += digit * factors[i];
        }

        // 计算余数
        int remainder = sum % 11;

        // 验证最后一位
        char lastChar = id.charAt(17);
        if (remainder == 2) {
            return lastChar == 'X' || lastChar == 'x';
        } else {
            return lastChar == lastDigits[remainder];
        }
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
