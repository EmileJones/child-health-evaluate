package personal.sun.project.hospital.assess.util;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

public class StringExcelUtil {
    public static String getSubStringFromStartToEnd(String originalString, String start, String end) {
        int startIndex = originalString.indexOf(start);
        int endIndex = originalString.indexOf(end);
        if (startIndex != -1 && endIndex != -1) return originalString.substring(startIndex + 1, endIndex).replaceAll("\\s+", "");
        return "";
    }

    public static String getSubStringFromStart(String originalString, String start) {
        int startIndex = originalString.indexOf(start);
        if (startIndex != -1) return originalString.substring(startIndex + 1, originalString.length() - 1).replaceAll("\\s+", "");
        return "";
    }

    public static String getSubStringToEnd(String originalString, String end) {
        int endIndex = originalString.indexOf(end);
        if (endIndex != -1) return originalString.substring(0, endIndex).replaceAll("\\s+", "");
        return "";
    }

    public static List<String> spiltString(String originalString){
       return Arrays.asList(originalString.replaceAll("\\s+", "").split("[,;/，；、]"));
    }

    public static Date StringToDate(String originalString){
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        try {
            return sdf.parse(originalString);
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
    }
}
