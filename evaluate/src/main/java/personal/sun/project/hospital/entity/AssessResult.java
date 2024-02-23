package personal.sun.project.hospital.entity;

import java.util.List;

/**
 * @author sunhongfei
 */
public class AssessResult {
    /**
     * 身高评估
     */
    private String ageHeight;
    /**
     * 体重评估
     */
    private String ageWeight;
    /**
     * 匀称度评估
     */
    private String heightWeight;
    /**
     * hb评估
     */
    private String hb;
    /**
     * 视力评估
     */
    private List<String> eyesight;
    /**
     * 屈光评估
     */
    private List<String> refraction;

    public String getAgeHeight() {
        return ageHeight;
    }

    public void setAgeHeight(String ageHeight) {
        this.ageHeight = ageHeight;
    }

    public String getAgeWeight() {
        return ageWeight;
    }

    public void setAgeWeight(String ageWeight) {
        this.ageWeight = ageWeight;
    }

    public String getHeightWeight() {
        return heightWeight;
    }

    public void setHeightWeight(String heightWeight) {
        this.heightWeight = heightWeight;
    }

    public String getHb() {
        return hb;
    }

    public void setHb(String hb) {
        this.hb = hb;
    }

    public List<String> getEyesight() {
        return eyesight;
    }

    public void setEyesight(List<String> eyesight) {
        this.eyesight = eyesight;
    }

    public List<String> getRefraction() {
        return refraction;
    }

    public void setRefraction(List<String> refraction) {
        this.refraction = refraction;
    }

    @Override
    public String toString() {
        return "AssessResult{" +
                "ageHeight='" + ageHeight + '\'' +
                ", ageWeight='" + ageWeight + '\'' +
                ", heightWeight='" + heightWeight + '\'' +
                ", hb='" + hb + '\'' +
                ", eyesight=" + eyesight +
                ", refraction=" + refraction +
                '}';
    }
}
