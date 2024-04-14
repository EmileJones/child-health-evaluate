package personal.sun.utils;

public class NumberUtil {
    public static boolean isDouble(String str) {
        try {
            Double.parseDouble(str);
        } catch (NumberFormatException e) {
            return false;
        }
        return true;
    }

    public static boolean isInteger(String str) {
        try {
            Integer.parseInt(str);
        } catch (NumberFormatException e) {
            return false;
        }
        return true;
    }

    public static String toHexString(byte[] source){
        StringBuilder sb = new StringBuilder();
        for (byte b : source) {
            sb.append(String.format("%02x", b));
        }
        return sb.toString();
    }
}
