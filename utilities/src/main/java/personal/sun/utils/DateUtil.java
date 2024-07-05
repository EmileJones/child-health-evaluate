package personal.sun.utils;

import org.joda.time.DateTime;
import org.joda.time.format.DateTimeFormat;
import org.joda.time.format.DateTimeFormatter;

import java.util.*;
import java.util.stream.Collectors;

public class DateUtil {
    public static int getYear(Date date) {
        DateTime dateTime = new DateTime(date);
        return dateTime.getYear();
    }

    public static Date parse(String dateStr) {
        if (Objects.isNull(dateStr))
            return null;
        String[] split = dateStr.strip().split("[,|.|\\-|/|:|\\s]");
        if (split.length == 1){
            try {
                return DateTimeFormat.forPattern("yyyyMMdd").parseDateTime(split[0]).toDate();
            }catch (IllegalArgumentException e){
                // do nothing
            }
            try {
                return DateTimeFormat.forPattern("yyMMdd").parseDateTime(split[0]).toDate();
            }catch (IllegalArgumentException e){
                // do nothing
            }
        }
        if (split.length < 3)
            throw new IllegalArgumentException("dateStr is not a date format");
        List<Integer> integers = Arrays.stream(split).map(Integer::parseInt).toList();
        switch (integers.size()) {
            case 3 -> {
                String date = String.format("%04d/%02d/%02d", integers.get(0), integers.get(1), integers.get(2));
                return DateTimeFormat.forPattern("yyyy/MM/dd").parseDateTime(date).toDate();
            }
            case 4 -> {
                String date = String.format("%04d/%02d/%02d %02d", integers.get(0), integers.get(1), integers.get(2), integers.get(3));
                return DateTimeFormat.forPattern("yyyy/MM/dd hh").parseDateTime(date).toDate();
            }
            case 5 -> {
                String date = String.format("%04d/%02d/%02d %02d:%02d", integers.get(0), integers.get(1), integers.get(2), integers.get(3), integers.get(4));
                return DateTimeFormat.forPattern("yyyy/MM/dd hh:mm").parseDateTime(date).toDate();
            }
            default -> {
                String date = String.format("%04d/%02d/%02d %02d:%02d:%02d", integers.get(0), integers.get(1), integers.get(2), integers.get(3), integers.get(4), integers.get(5));
                return DateTimeFormat.forPattern("yyyy/MM/dd hh:mm:dd").parseDateTime(date).toDate();
            }
        }
    }

    public static boolean isDateStr(String dateStr) {
        if (Objects.isNull(dateStr))
            return false;
        String[] split = dateStr.split("[,|.|\\-|/|:|\\s]");
        if (split.length != 3)
            return false;
        try {
            StringJoiner stringJoiner = new StringJoiner("/");
            stringJoiner.add(split[0]);
            stringJoiner.add(split[1]);
            stringJoiner.add(split[2]);
            DateTime.parse(stringJoiner.toString(), DateTimeFormat.forPattern("yyyy/MM/dd"));
        } catch (IllegalArgumentException e) {
            return false;
        }
        return true;
    }


    public static String formatDate(Date date) {
        DateTime dateTime = new DateTime(Objects.requireNonNull(date));
        return dateTime.toString("yyyy/MM/dd");
    }
}
