package personal.sun.project.hospital.entity.statistics;

public class Statistics {
    private Integer year;
    private String school;
    private String clazz;
    private BodyStatusStatistics bodyStatistics;
    private SpiritStatusStatistics spiritStatusStatistics;
    private OralStatusStatistics oralStatusStatistics;
    private VisionStatusStatistics visionStatusStatistics;
    private OtherIllsStatistics otherIllsStatistics;
    private BodyStatusStatistics underFiveYearsOldBodyStatistics;
    private VisionStatusStatistics betweenSixAndSevenYearsOldVisionStatusStatistics;

    public BodyStatusStatistics getBodyStatistics() {
        return bodyStatistics;
    }

    public void setBodyStatistics(BodyStatusStatistics bodyStatistics) {
        this.bodyStatistics = bodyStatistics;
    }

    public BodyStatusStatistics getUnderFiveYearsOldBodyStatistics() {
        return underFiveYearsOldBodyStatistics;
    }

    public void setUnderFiveYearsOldBodyStatistics(BodyStatusStatistics underFiveYearsOldBodyStatistics) {
        this.underFiveYearsOldBodyStatistics = underFiveYearsOldBodyStatistics;
    }

    public SpiritStatusStatistics getSpiritStatusStatistics() {
        return spiritStatusStatistics;
    }

    public void setSpiritStatusStatistics(SpiritStatusStatistics spiritStatusStatistics) {
        this.spiritStatusStatistics = spiritStatusStatistics;
    }

    public OralStatusStatistics getOralStatusStatistics() {
        return oralStatusStatistics;
    }

    public void setOralStatusStatistics(OralStatusStatistics oralStatusStatistics) {
        this.oralStatusStatistics = oralStatusStatistics;
    }

    public VisionStatusStatistics getVisionStatusStatistics() {
        return visionStatusStatistics;
    }

    public void setVisionStatusStatistics(VisionStatusStatistics visionStatusStatistics) {
        this.visionStatusStatistics = visionStatusStatistics;
    }

    public VisionStatusStatistics getBetweenSixAndSevenYearsOldVisionStatusStatistics() {
        return betweenSixAndSevenYearsOldVisionStatusStatistics;
    }

    public void setBetweenSixAndSevenYearsOldVisionStatusStatistics(VisionStatusStatistics betweenSixAndSevenYearsOldVisionStatusStatistics) {
        this.betweenSixAndSevenYearsOldVisionStatusStatistics = betweenSixAndSevenYearsOldVisionStatusStatistics;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public String getSchool() {
        return school;
    }

    public void setSchool(String school) {
        this.school = school;
    }

    public String getClazz() {
        return clazz;
    }

    public void setClazz(String clazz) {
        this.clazz = clazz;
    }

    public OtherIllsStatistics getOtherIllsStatistics() {
        return otherIllsStatistics;
    }

    public void setOtherIllsStatistics(OtherIllsStatistics otherIllsStatistics) {
        this.otherIllsStatistics = otherIllsStatistics;
    }

    @Override
    public String toString() {
        return "Statistics{" +
                "year=" + year +
                ", school='" + school + '\'' +
                ", clazz='" + clazz + '\'' +
                ", underSevenYearsOldBodyStatistics=" + bodyStatistics +
                ", underFiveYearsOldBodyStatistics=" + underFiveYearsOldBodyStatistics +
                ", spiritStatusStatistics=" + spiritStatusStatistics +
                ", oralStatusStatistics=" + oralStatusStatistics +
                ", underSevenYearsOldVisionStatusStatistics=" + visionStatusStatistics +
                ", underFiveYearsOldVisionStatusStatistics=" + betweenSixAndSevenYearsOldVisionStatusStatistics +
                ", otherIllsStatistics=" + otherIllsStatistics +
                '}';
    }
}
