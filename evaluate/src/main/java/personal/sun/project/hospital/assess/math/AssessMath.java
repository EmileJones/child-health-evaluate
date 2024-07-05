package personal.sun.project.hospital.assess.math;

import org.springframework.stereotype.Component;

import java.util.*;

/**
 * @author 冯洋
 */
@Component
public class AssessMath {
    public String spiritAssess(List<String> spirit) {
        if (Objects.isNull(spirit))
            return null;
        if (spirit.isEmpty())
            return null;
        return "心理发育偏异";
    }

    public String headCircumferenceAssess(Integer age, Float headCircumference, Map<Integer, List<Float>> headCircumferenceAssessStandardData) {
        if (Objects.isNull(headCircumference) || Objects.isNull(age))
            return null;

        List<Float> headCircumferenceList = null;
        while (Objects.isNull(headCircumferenceList)) {
            headCircumferenceList = headCircumferenceAssessStandardData.get(age);
            age--;
        }

        if (headCircumference < headCircumferenceList.get(0)) return "超下";
        if (headCircumference >= headCircumferenceList.get(0) && headCircumference < headCircumferenceList.get(1)) return "下";
        if (headCircumference >= headCircumferenceList.get(1) && headCircumference < headCircumferenceList.get(2)) return "中下";
        if (headCircumference >= headCircumferenceList.get(2) && headCircumference < headCircumferenceList.get(4)) return "中";
        if (headCircumference >= headCircumferenceList.get(4) && headCircumference < headCircumferenceList.get(5)) return "中上";
        if (headCircumference >= headCircumferenceList.get(5) && headCircumference < headCircumferenceList.get(6)) return "上";
        if (headCircumference >= headCircumferenceList.get(6)) return "超上";
        return null;
    }

    public String heightAssess(Integer age, Float height,
                               Map<Integer, List<Float>> heightAssessStandardData) {
        if (Objects.isNull(height) || Objects.isNull(age))
            return null;

        List<Float> heightList = null;
        while (Objects.isNull(heightList)) {
            heightList = heightAssessStandardData.get(age);
            age--;
        }
        Objects.requireNonNull(heightList);
        if (height < heightList.get(0)) return "重度生长迟缓";
        if (height >= heightList.get(0) && height < heightList.get(1)) return "生长迟缓";
        if (height >= heightList.get(1) && height < heightList.get(2)) return "中下";
        if (height >= heightList.get(2) && height < heightList.get(4)) return "中";
        if (height >= heightList.get(4) && height < heightList.get(5)) return "中上";
        if (height >= heightList.get(5) && height < heightList.get(6)) return "上";
        if (height >= heightList.get(6)) return "超上";
        return null;
    }

    public String heightAssess(Integer age, Float height, Float lastYearHeight,
                               Map<Integer, List<Float>> heightAssessStandardData) {
        if (Objects.isNull(height) || Objects.isNull(age))
            return null;
        if (Objects.nonNull(lastYearHeight) && height - lastYearHeight < 5)
            return "一年生长不足5cm";


        List<Float> heightList = null;
        while (Objects.isNull(heightList)) {
            heightList = heightAssessStandardData.get(age);
            age--;
        }
        Objects.requireNonNull(heightList);
        if (height < heightList.get(0)) return "重度生长迟缓";
        if (height >= heightList.get(0) && height < heightList.get(1)) return "生长迟缓";
        if (height >= heightList.get(1) && height < heightList.get(2)) return "中下";
        if (height >= heightList.get(2) && height < heightList.get(4)) return "中";
        if (height >= heightList.get(4) && height < heightList.get(5)) return "中上";
        if (height >= heightList.get(5) && height < heightList.get(6)) return "上";
        if (height >= heightList.get(6)) return "超上";
        return null;
    }

    public String weightAssess(Integer age, Float weight,
                               Map<Integer, List<Float>> weightAssessStandardData) {
        if (Objects.isNull(weight) || Objects.isNull(age))
            return null;
        List<Float> weightList = null;
        while (Objects.isNull(weightList)) {
            weightList = weightAssessStandardData.get(age);
            age--;
        }
        Objects.requireNonNull(weightList);
        if (weight < weightList.get(0)) return "重度低体重";
        else if (weight >= weightList.get(0) && weight < weightList.get(1)) return "低体重";
        else if (weight >= weightList.get(1) && weight < weightList.get(2)) return "中下";
        else if (weight >= weightList.get(2) && weight < weightList.get(4)) return "中";
        else if (weight >= weightList.get(4) && weight < weightList.get(5)) return "中上";
        else if (weight >= weightList.get(5) && weight < weightList.get(6)) return "上";
        else if (weight >= weightList.get(6)) return "超上";
        return null;
    }

    /**
     * 小于两岁使用这个方法评估bmi
     */
    public String bmiAssess(Float height, Float weight,
                            Map<Float, List<Float>> bmiAssessStandardData) {
        if (Objects.isNull(height) || Objects.isNull(weight))
            return null;
        List<Float> weightList = null;
        Float tempHeight = (float) Math.ceil(height.doubleValue());
        while (Objects.isNull(weightList) && tempHeight >= 45) {
            weightList = bmiAssessStandardData.get(tempHeight);
            tempHeight--;
        }
        return bmiAssess(weight, Objects.requireNonNull(weightList));
    }

    /**
     * 大于等于两岁使用这个方法评估bmi
     */
    public String bmiAssess(Integer age, Float height, Float weight,
                            Map<Integer, List<Float>> bmiAssessStandardData) {
        if (Objects.isNull(height) || Objects.isNull(weight) || Objects.isNull(age))
            return null;
        List<Float> sdList = null;
        while (Objects.isNull(sdList) && age > 0) {
            sdList = bmiAssessStandardData.get(age);
            age--;
        }
        Float sd = weight * 10000 / height / height;
        return bmiAssess(sd, Objects.requireNonNull(sdList));
    }

    private String bmiAssess(Float number, List<Float> standardData) {
        if (number < standardData.get(0)) return "重度消瘦";
        else if (number >= standardData.get(0) && number < standardData.get(1)) return "消瘦";
        else if (number >= standardData.get(1) && number < standardData.get(2)) return "中下";
        else if (number >= standardData.get(2) && number < standardData.get(4)) return "中";
        else if (number >= standardData.get(4) && number < standardData.get(5)) return "超重";
        else if (number >= standardData.get(5) && number < standardData.get(6)) return "肥胖";
        else if (number >= standardData.get(6)) return "重度肥胖";
        return null;
    }


    public String hbAssess(Float hb,
                           List<Integer> hbAssessStandardData) {
        if (Objects.isNull(hb))
            return null;
        String evaluation = "未知";
        int hbInt = (int) Double.parseDouble(hb.toString());
        if (hbInt < hbAssessStandardData.get(0)) return "极重度贫血";
        else if (hbInt < hbAssessStandardData.get(1) && hbInt >= hbAssessStandardData.get(0)) return "重度贫血";
        else if (hbInt < hbAssessStandardData.get(2) && hbInt >= hbAssessStandardData.get(1)) return "中度贫血";
        else if (hbInt < hbAssessStandardData.get(3) && hbInt >= hbAssessStandardData.get(2)) return "轻度贫血";
        else if (hbInt >= hbAssessStandardData.get(3)) return "zc";
        return evaluation;
    }

    public List<String> eyeSightAssess(Integer age, Float rightEyeSight, Float leftEyeSight, Collection<String> eyeSightIll) {

        if (Objects.isNull(rightEyeSight) && Objects.isNull(leftEyeSight))
            return null;

        if (Objects.isNull(leftEyeSight) || Objects.isNull(rightEyeSight))
            return List.of("数据不足");
        ArrayList<String> result = new ArrayList<>();
        if (Math.abs(rightEyeSight - leftEyeSight) >= 0.2)
            result.add("视力参差");
        String s = null;
        if (age >= 5 * 12) {
            s = evaluateEyeSightCondition(rightEyeSight, leftEyeSight, 5F);
        } else if (age >= 4 * 12) {
            s = evaluateEyeSightCondition(rightEyeSight, leftEyeSight, 4.9F);
        } else if (age >= 3 * 12) {
            s = evaluateEyeSightCondition(rightEyeSight, leftEyeSight, 4.8F);
        }
        if (Objects.nonNull(s))
            result.add(s);

        if (result.isEmpty())
            result.add("zc");

        return result;
    }


    private String evaluateEyeSightCondition(Float rightEyeVision, Float leftEyeVision, Float standardNumber) {
        boolean left = false;
        boolean right = false;

        if (leftEyeVision < standardNumber)
            left = true;

        if (rightEyeVision < standardNumber)
            right = true;

        if (left && right)
            return "双眼视力低常";
        else if (left)
            return "左眼视力低常";
        else if (right)
            return "右眼视力低常";
        return null;
    }

    public List<String> refractiveAssess(Integer age, Float rightSphericalMirror, Float leftSphericalMirror,
                                         Float rightColumnMirror, Float leftColumnMirror, Collection<String> eyeSightIll) {
        if (Objects.nonNull(eyeSightIll) && eyeSightIll.contains("不读数")) {
            eyeSightIll.remove("不读数");
            return List.of("不读数");
        }

        if (Objects.isNull(rightSphericalMirror) && Objects.isNull(leftSphericalMirror) && Objects.isNull(rightColumnMirror) && Objects.isNull(leftColumnMirror))
            return null;
        if (Objects.isNull(rightSphericalMirror) || Objects.isNull(leftSphericalMirror) || Objects.isNull(rightColumnMirror) || Objects.isNull(leftColumnMirror))
            return List.of("数据不足");
        ArrayList<String> strings = new ArrayList<>();
        String astigmatism = assessAstigmatism(age, rightColumnMirror, leftColumnMirror);
        if (Objects.nonNull(astigmatism))
            strings.add(astigmatism);
        String presbyopia = assessPresbyopia(age, rightSphericalMirror, leftSphericalMirror);
        if (Objects.nonNull(presbyopia))
            strings.add(presbyopia);
        String myopic = assessMyopic(age, rightSphericalMirror, leftSphericalMirror);
        if (Objects.nonNull(myopic))
            strings.add(myopic);
        String anisometropia = assessAnisometropia(rightColumnMirror, leftColumnMirror, rightSphericalMirror, leftSphericalMirror);
        if (Objects.nonNull(anisometropia))
            strings.add(anisometropia);
        String hrd = assessHrd(rightColumnMirror, leftColumnMirror, rightSphericalMirror, leftSphericalMirror);
        if (Objects.nonNull(hrd) && !strings.contains("双眼近视") && !strings.contains("双眼远视")) {
            if ("双眼远视储备不足".equals(hrd)) {
                if (strings.contains("左眼近视") || strings.contains("左眼远视"))
                    strings.add("右眼远视储备不足");
                else if (strings.contains("右眼近视") || strings.contains("右眼远视"))
                    strings.add("左眼远视储备不足");
                else
                    strings.add(hrd);
            } else if ("左眼远视储备不足".equals(hrd) && !strings.contains("左眼近视") && !strings.contains("左眼远视"))
                strings.add(hrd);
            else if ("右眼远视储备不足".equals(hrd) && !strings.contains("右眼近视") && !strings.contains("右眼远视"))
                strings.add(hrd);
        }
        if (strings.isEmpty())
            return List.of("zc");
        return strings;
    }

    // 散光
    private String assessAstigmatism(Integer age, Float rightColumnMirror, Float leftColumnMirror) {
        boolean right = false;
        boolean left = false;

        rightColumnMirror = Math.abs(rightColumnMirror);
        leftColumnMirror = Math.abs(leftColumnMirror);
        if (age >= 12 * 6) {
            if (rightColumnMirror >= 1)
                right = true;
            if (leftColumnMirror >= 1)
                left = true;
        } else if (age >= 12 * 3) {
            if (rightColumnMirror >= 1.5)
                right = true;
            if (leftColumnMirror >= 1.5)
                left = true;
        } else if (age >= 6) {
            if (rightColumnMirror >= 2)
                right = true;
            if (leftColumnMirror >= 2)
                left = true;
        }

        if (right && left)
            return "双眼散光";
        if (right)
            return "右眼散光";
        if (left)
            return "左眼散光";
        return null;
    }

    // 远视
    private String assessPresbyopia(Integer age, Float rightSphericalMirror, Float leftSphericalMirror) {
        boolean right = false;
        boolean left = false;
        if (age >= 12 * 6) {
            if (rightSphericalMirror >= 2)
                right = true;
            if (leftSphericalMirror >= 2)
                left = true;
        } else if (age >= 12 * 3) {
            if (rightSphericalMirror >= 3)
                right = true;
            if (leftSphericalMirror >= 3)
                left = true;
        } else if (age >= 6) {
            if (rightSphericalMirror >= 3.5)
                right = true;
            if (leftSphericalMirror >= 3.5)
                left = true;
        }

        if (right && left)
            return "双眼远视";
        if (right)
            return "右眼远视";
        if (left)
            return "左眼远视";
        return null;
    }

    // 近视
    private String assessMyopic(Integer age, Float rightSphericalMirror, Float leftSphericalMirror) {
        boolean right = false;
        boolean left = false;

        if (rightSphericalMirror < -0.5)
            right = true;
        if (leftSphericalMirror < -0.5)
            left = true;

        if (right && left)
            return "双眼近视";
        if (right)
            return "右眼近视";
        if (left)
            return "左眼近视";
        return null;
    }

    // 屈光参差
    private String assessAnisometropia(Float rightColumnMirror, Float leftColumnMirror,
                                       Float rightSphericalMirror, Float leftSphericalMirror) {
        if (Math.abs(rightSphericalMirror - leftSphericalMirror) >= 2 || Math.abs(rightColumnMirror - leftColumnMirror) >= 1.5)
            return "屈光参差";
        return null;
    }

    // 远视储备不足
    private String assessHrd(Float rightColumnMirror, Float leftColumnMirror,
                             Float rightSphericalMirror, Float leftSphericalMirror) {
        boolean right = false;
        boolean left = false;
        if (rightSphericalMirror + rightColumnMirror / 2 < 0)
            right = true;
        if (leftSphericalMirror + leftColumnMirror / 2 < 0)
            left = true;

        if (right && left)
            return "双眼远视储备不足";
        if (left)
            return "左眼远视储备不足";
        if (right)
            return "右眼远视储备不足";
        return null;
    }
}
