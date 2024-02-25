package personal.sun.project.hosptial.utils;

public class NumberUtil {
    public static boolean isNumber(String str) {
        try {
            Double.parseDouble(str);
        } catch (NumberFormatException e) {
            return false;
        }

        return true;
    }
}
