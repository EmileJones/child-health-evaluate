package personal.sun.project.hospital.utils;

import java.time.Year;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * @author sunhongfei
 */
public class DatumConverter {
    public static String ageToString(Integer month) {
        if (Objects.isNull(month))
            return null;
        Integer year = month / 12;
        month = month % 12;
        return String.format("%02d年%02d月", year, month);
    }

    public static Integer stringToAge(String ageString) {
        if (Objects.isNull(ageString))
            return null;
        Scanner scanner = new Scanner(ageString);
        Pattern patternOne = Pattern.compile("(0[0-9]|[0-9])年(0[1-9]|1[0-2]|[1-9])月");
        Matcher matcher = patternOne.matcher(scanner.nextLine());
        int year = 0;
        int month = 0;
        if (matcher.find()) {
            year = Integer.parseInt(matcher.group(1));
            month = Integer.parseInt(matcher.group(2));
        } else throw new IllegalArgumentException("年龄输入格式异常");
        return year * 12 + month;
    }

    public static Integer stringToAgeFemaleBMI(String ageString) {
        if (Objects.isNull(ageString))
            return null;
        if (ageString.contains("0")) {
            return 0;
        }
        Pattern patternOne = Pattern.compile("^(0?[1-9]|1[0-2])\\s+月$");
        Pattern patternTwo = Pattern.compile("^(0?[1-9]|1[0-2])\\s+岁$");
        Pattern patternThree = Pattern.compile("^(0?[1-9]|1[0-2])\\s+岁\\s+(0?[1-9]|1[0-2])\\s+月$");
        Matcher matcherOne = patternOne.matcher(new Scanner(ageString).nextLine());
        Matcher matcherTwo = patternTwo.matcher(new Scanner(ageString).nextLine());
        Matcher matcherThree = patternThree.matcher(new Scanner(ageString).nextLine());
        int year = 0;
        int month = 0;
        if (matcherOne.find()) {
            month = Integer.parseInt(matcherOne.group(1));
            return month;
        } else if (matcherTwo.find()) {
            year = Integer.parseInt(matcherTwo.group(1));
            return year * 12;
        } else if (matcherThree.find()) {
            year = Integer.parseInt(matcherThree.group(1));
            month = Integer.parseInt(matcherThree.group(2));
            return year * 12 + month;
        } else throw new IllegalArgumentException("年龄输入格式异常");
    }

    public static String oralIllsListToString(List<String> oralIlls) {
        if (Objects.isNull(oralIlls))
            return null;
        return String.join(",", oralIlls);
    }

    public static List<String> stringToIllsList(String oralIllString) {
        if (Objects.isNull(oralIllString))
            return null;
        return Arrays.stream(oralIllString.split(",")).toList();
    }

    public static Integer getMouth(String year, String mouth) {
        int yearInt = Integer.parseInt(year);
        int mouthInt = Integer.parseInt(mouth);
        return yearInt * 12 + mouthInt;
    }
}
