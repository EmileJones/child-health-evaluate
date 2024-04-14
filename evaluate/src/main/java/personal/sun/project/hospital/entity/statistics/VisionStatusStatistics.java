package personal.sun.project.hospital.entity.statistics;

public class VisionStatusStatistics {
    private Long shouldBeInspectedNum;
    private Long eyesightInspectNum;
    private Long refractionInspectNum;
    private Long hypopsiaNum;
    private Long greatGapEyesightNum;
    private Long shortsightednessNum;
    private Long longsightednessNum;
    private Long AstigmatismNum;
    private Long greatGapRefractionNum;
    private Long deficiencyStoreOfLongsightednessNum;
    private Long otherVisionIllsNum;

    public Long getShouldBeInspectedNum() {
        return shouldBeInspectedNum;
    }

    public void setShouldBeInspectedNum(Long shouldBeInspectedNum) {
        this.shouldBeInspectedNum = shouldBeInspectedNum;
    }

    public Long getEyesightInspectNum() {
        return eyesightInspectNum;
    }

    public void setEyesightInspectNum(Long eyesightInspectNum) {
        this.eyesightInspectNum = eyesightInspectNum;
    }

    public Long getRefractionInspectNum() {
        return refractionInspectNum;
    }

    public void setRefractionInspectNum(Long refractionInspectNum) {
        this.refractionInspectNum = refractionInspectNum;
    }

    public Long getHypopsiaNum() {
        return hypopsiaNum;
    }

    public void setHypopsiaNum(Long hypopsiaNum) {
        this.hypopsiaNum = hypopsiaNum;
    }

    public Long getGreatGapEyesightNum() {
        return greatGapEyesightNum;
    }

    public void setGreatGapEyesightNum(Long greatGapEyesightNum) {
        this.greatGapEyesightNum = greatGapEyesightNum;
    }

    public Long getShortsightednessNum() {
        return shortsightednessNum;
    }

    public void setShortsightednessNum(Long shortsightednessNum) {
        this.shortsightednessNum = shortsightednessNum;
    }

    public Long getLongsightednessNum() {
        return longsightednessNum;
    }

    public void setLongsightednessNum(Long longsightednessNum) {
        this.longsightednessNum = longsightednessNum;
    }

    public Long getAstigmatismNum() {
        return AstigmatismNum;
    }

    public void setAstigmatismNum(Long astigmatismNum) {
        AstigmatismNum = astigmatismNum;
    }

    public Long getGreatGapRefractionNum() {
        return greatGapRefractionNum;
    }

    public void setGreatGapRefractionNum(Long greatGapRefractionNum) {
        this.greatGapRefractionNum = greatGapRefractionNum;
    }

    public Long getDeficiencyStoreOfLongsightednessNum() {
        return deficiencyStoreOfLongsightednessNum;
    }

    public void setDeficiencyStoreOfLongsightednessNum(Long deficiencyStoreOfLongsightednessNum) {
        this.deficiencyStoreOfLongsightednessNum = deficiencyStoreOfLongsightednessNum;
    }

    public Long getOtherVisionIllsNum() {
        return otherVisionIllsNum;
    }

    public void setOtherVisionIllsNum(Long otherVisionIllsNum) {
        this.otherVisionIllsNum = otherVisionIllsNum;
    }

    @Override
    public String toString() {
        return "VisionStatusStatistics{" +
                "shouldBeInspectedNum=" + shouldBeInspectedNum +
                ", eyesightInspectNum=" + eyesightInspectNum +
                ", refractionInspectNum=" + refractionInspectNum +
                ", hypopsiaNum=" + hypopsiaNum +
                ", greatGapEyesightNum=" + greatGapEyesightNum +
                ", shortsightednessNum=" + shortsightednessNum +
                ", longsightednessNum=" + longsightednessNum +
                ", AstigmatismNum=" + AstigmatismNum +
                ", greatGapRefractionNum=" + greatGapRefractionNum +
                ", deficiencyStoreOfLongsightednessNum=" + deficiencyStoreOfLongsightednessNum +
                ", otherVisionIllsNum=" + otherVisionIllsNum +
                '}';
    }
}
