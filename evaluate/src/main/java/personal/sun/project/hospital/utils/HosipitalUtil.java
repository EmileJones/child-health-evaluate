package personal.sun.project.hospital.utils;

import personal.sun.project.hospital.statistics.sheetwriter.PatientsWriter;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * @author sunhongfei
 */
public class HosipitalUtil {
    private static Map<String, Integer> mapClassNameToInt;

    private static Map<String, Integer> getMapClassNameToInt() {
        if (Objects.nonNull(mapClassNameToInt))
            return mapClassNameToInt;
        mapClassNameToInt = new HashMap<>();
        InputStream classSortRule = PatientsWriter.class.getClassLoader().getResourceAsStream("ClassSortRule");
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(classSortRule));
        List<String> lines = bufferedReader.lines().collect(Collectors.toList());
        int nowValue = lines.size();
        for (String line : lines)
            mapClassNameToInt.put(line, nowValue--);
        return mapClassNameToInt;
    }

    public static String ageToString(Integer month) {
        if (Objects.isNull(month))
            return null;
        Integer year = month / 12;
        month = month % 12;
        return String.format("%02d岁%02d月", year, month);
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

    public static Integer getMouth(String year, String mouth) {
        int yearInt = Integer.parseInt(year);
        int mouthInt = Integer.parseInt(mouth);
        return yearInt * 12 + mouthInt;
    }

    public static int compareClassName(String aClassName, String bClassName) {
        int aValue = getMapClassNameToInt().getOrDefault(aClassName, 0);
        int bValue = getMapClassNameToInt().getOrDefault(bClassName, 0);
        int compare = aValue - bValue;;
        if (aValue == 0 && bValue == 0)
            compare = aClassName.compareTo(bClassName);
        return compare;
    }
}
