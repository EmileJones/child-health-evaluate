package personal.sun.project.hospital.assess.math;

import org.springframework.stereotype.Component;

import java.util.*;

/**
 * @author 冯洋
 */
@Component
public class AssessMath {
    public String heightAssess(Integer age, Float height,
                               Map<Integer, List<Float>> heightAssessStandardData) {
        if (Objects.isNull(height) || Objects.isNull(age))
            return null;

        List<Float> heightList = null;
        while (Objects.isNull(heightList)) {
            heightList = heightAssessStandardData.get(age);
            age--;
        }
        if (height < heightList.get(0)) return "重度生长迟缓";
        else if (height >= heightList.get(0) && height < heightList.get(1)) return "生长迟缓";
        else if (height >= heightList.get(1) && height < heightList.get(2)) return "中下";
        else if (height >= heightList.get(2) && height < heightList.get(4)) return "中";
        else if (height >= heightList.get(4) && height < heightList.get(5)) return "中上";
        else if (height >= heightList.get(5) && height < heightList.get(6)) return "上";
        else if (height >= heightList.get(6)) return "超上";
        return "";
    }

    public String weightAssess(Integer age, Float weight, Float height,
                               Map<Integer, List<Float>> weightAssessStandardData) {
        if (Objects.isNull(weight) || Objects.isNull(age))
            return null;
        List<Float> weightList = null;
        while (Objects.isNull(weightList)) {
            weightList = weightAssessStandardData.get(age);
            age--;
        }
        Float a = weight * 10000 / height / height;
        if (a < weightList.get(0)) return "重度低体重";
        else if (a >= weightList.get(0) && a < weightList.get(1)) return "低体重";
        else if (a >= weightList.get(1) && a < weightList.get(2)) return "中下";
        else if (a >= weightList.get(2) && a < weightList.get(4)) return "中";
        else if (a >= weightList.get(4) && a < weightList.get(5)) return "中上";
        else if (a >= weightList.get(5) && a < weightList.get(6)) return "上";
        return "";
    }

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
        if (weight < weightList.get(0)) return "重度消瘦";
        else if (weight >= weightList.get(0) && weight < weightList.get(1)) return "消瘦";
        else if (weight >= weightList.get(1) && weight < weightList.get(2)) return "中下";
        else if (weight >= weightList.get(2) && weight < weightList.get(4)) return "中";
        else if (weight >= weightList.get(4) && weight < weightList.get(5)) return "超重";
        else if (weight >= weightList.get(5) && weight < weightList.get(6)) return "肥胖";
        else if (weight >= weightList.get(6)) return "重度肥胖";
        return null;
    }

    public String bmiAssess(Integer age, Float height, Float weight,
                            Map<Integer, List<Float>> bmiAssessStandardData) {
        if (Objects.isNull(height) || Objects.isNull(weight) || Objects.isNull(age))
            return null;
        List<Float> sdList = null;
        while (Objects.isNull(sdList) && age > 0) {
            sdList = bmiAssessStandardData.get(age);
            age--;
        }
        Float sd = (float) (Math.round((weight / (height / 100)) * 10.0) / 10.0);
        if (weight < sdList.get(0)) return "重度消瘦";
        else if (weight >= sdList.get(0) && weight < sdList.get(1)) return "消瘦";
        else if (weight >= sdList.get(1) && weight < sdList.get(2)) return "中下";
        else if (weight >= sdList.get(2) && weight < sdList.get(4)) return "中";
        else if (weight >= sdList.get(4) && weight < sdList.get(5)) return "超重";
        else if (weight >= sdList.get(5) && weight < sdList.get(6)) return "肥胖";
        else if (weight >= sdList.get(6)) return "重度肥胖";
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

    public List<String> eyeSightAssess(Integer age, Float rightEyeSight, Float leftEyeSight,
                                       Map<Integer, List<String>> eyeSightAssessStandardData) {
        if (Objects.isNull(rightEyeSight) || Objects.isNull(leftEyeSight))
            return List.of("数据不足");
        ArrayList<String> result = new ArrayList<>();
        if (Math.abs(rightEyeSight - leftEyeSight) >= 2)
            result.add("视力参差");
        if (age >= 60) {
            result.add(evaluateEyeSightCondition(eyeSightAssessStandardData.get(60), rightEyeSight, leftEyeSight));
        } else if (age >= 48) {
            result.add(evaluateEyeSightCondition(eyeSightAssessStandardData.get(48), rightEyeSight, leftEyeSight));
        } else if (age >= 36) {
            result.add(evaluateEyeSightCondition(eyeSightAssessStandardData.get(36), rightEyeSight, leftEyeSight));
        }
        if (result.isEmpty())
            return null;
        return result;
    }

    private String result(Integer value) {
        return switch (value) {
            case 0 -> "zc";
            case 1 -> "左眼视力低常";
            case 2 -> "右眼视力低常";
            case 3 -> "双眼视力低常";
            default -> "";
        };
    }

    private String evaluateEyeSightCondition(List<String> conditions, Float rightEyeVision, Float leftEyeVision) {
        for (String condition : conditions) {
            String[] split = condition.split("且");
            String R = split[0];
            String RValue = R.substring(2);
            String L = split[1];
            String LValue = L.substring(2);
            if (rightEyeVision >= Float.parseFloat(RValue) && leftEyeVision >= Float.parseFloat(LValue)) {
                return result(0);
            } else if (rightEyeVision >= Float.parseFloat(RValue) && leftEyeVision < Float.parseFloat(LValue)) {
                return result(1);
            } else if (rightEyeVision < Float.parseFloat(RValue) && leftEyeVision >= Float.parseFloat(LValue)) {
                return result(2);
            } else if (rightEyeVision < Float.parseFloat(RValue) && leftEyeVision < Float.parseFloat(LValue)) {
                return result(3);
            }
        }
        return null;
    }

    public List<String> refractiveAssess(Integer age, Float rightSphericalMirror, Float leftSphericalMirror,
                                         Float rightColumnMirror, Float leftColumnMirror) {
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
        if (Objects.nonNull(hrd) && !strings.contains("双眼近视")) {
            if ("双眼远视储备不足".equals(hrd)) {
                if (strings.contains("左眼近视"))
                    strings.add("右眼远视储备不足");
                else if (strings.contains("右眼近视"))
                    strings.add("左眼远视储备不足");
                else
                    strings.add(hrd);
            } else if ("左眼远视储备不足".equals(hrd) && !strings.contains("左眼近视"))
                strings.add(hrd);
            else if ("右眼远视储备不足".equals(hrd) && !strings.contains("右眼近视"))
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

        if (age >= 12 * 6) {
            if (rightColumnMirror > 1)
                right = true;
            if (leftColumnMirror > 1)
                left = true;
        } else if (age >= 12 * 3) {
            if (rightColumnMirror > 1.5)
                right = true;
            if (leftColumnMirror > 1.5)
                left = true;
        } else if (age >= 6) {
            if (rightColumnMirror > 2)
                right = true;
            if (leftColumnMirror > 2)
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
            if (rightSphericalMirror > 2)
                right = true;
            if (leftSphericalMirror > 2)
                left = true;
        } else if (age >= 12 * 3) {
            if (rightSphericalMirror > 3)
                right = true;
            if (leftSphericalMirror > 3)
                left = true;
        } else if (age >= 6) {
            if (rightSphericalMirror > 3.5)
                right = true;
            if (leftSphericalMirror > 3.5)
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
