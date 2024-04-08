package personal.sun.project.hospital.entity.statistics;

public class BodyStatusStatistics {
    private Long shouldBeInspectedNum;
    private Long actuallyInspectedNum;
    private Long lowWeightNum;
    private Long growthRetardationNum;
    private Long lowBmiNum;
    private Long superBmiNum;
    private Long extraSuperBmiNum;
    private Long mildAnemiaNum;
    private Long moderateToSevereAnemiaNum;

    public Long getShouldBeInspectedNum() {
        return shouldBeInspectedNum;
    }

    public void setShouldBeInspectedNum(Long shouldBeInspectedNum) {
        this.shouldBeInspectedNum = shouldBeInspectedNum;
    }

    public Long getActuallyInspectedNum() {
        return actuallyInspectedNum;
    }

    public void setActuallyInspectedNum(Long actuallyInspectedNum) {
        this.actuallyInspectedNum = actuallyInspectedNum;
    }

    public Long getLowWeightNum() {
        return lowWeightNum;
    }

    public void setLowWeightNum(Long lowWeightNum) {
        this.lowWeightNum = lowWeightNum;
    }

    public Long getGrowthRetardationNum() {
        return growthRetardationNum;
    }

    public void setGrowthRetardationNum(Long growthRetardationNum) {
        this.growthRetardationNum = growthRetardationNum;
    }

    public Long getLowBmiNum() {
        return lowBmiNum;
    }

    public void setLowBmiNum(Long lowBmiNum) {
        this.lowBmiNum = lowBmiNum;
    }

    public Long getSuperBmiNum() {
        return superBmiNum;
    }

    public void setSuperBmiNum(Long superBmiNum) {
        this.superBmiNum = superBmiNum;
    }

    public Long getExtraSuperBmiNum() {
        return extraSuperBmiNum;
    }

    public void setExtraSuperBmiNum(Long extraSuperBmiNum) {
        this.extraSuperBmiNum = extraSuperBmiNum;
    }

    public Long getMildAnemiaNum() {
        return mildAnemiaNum;
    }

    public void setMildAnemiaNum(Long mildAnemiaNum) {
        this.mildAnemiaNum = mildAnemiaNum;
    }

    public Long getModerateToSevereAnemiaNum() {
        return moderateToSevereAnemiaNum;
    }

    public void setModerateToSevereAnemiaNum(Long moderateToSevereAnemiaNum) {
        this.moderateToSevereAnemiaNum = moderateToSevereAnemiaNum;
    }

    @Override
    public String toString() {
        return "BodyStatusStatistics{" +
                "shouldBeInspectedNum=" + shouldBeInspectedNum +
                ", actuallyInspectedNum=" + actuallyInspectedNum +
                ", lowWeightNum=" + lowWeightNum +
                ", growthRetardationNum=" + growthRetardationNum +
                ", lowBmiNum=" + lowBmiNum +
                ", superBmiNum=" + superBmiNum +
                ", extraSuperBmiNum=" + extraSuperBmiNum +
                ", mildAnemiaNum=" + mildAnemiaNum +
                ", moderateToSevereAnemiaNum=" + moderateToSevereAnemiaNum +
                '}';
    }
}
