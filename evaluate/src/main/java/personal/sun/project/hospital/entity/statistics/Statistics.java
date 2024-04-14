package personal.sun.project.hospital.entity.statistics;

public class Statistics {
    private Integer year;
    private String school;
    private String clazz;
    private BodyStatusStatistics underSevenYearsOldBodyStatistics;
    private BodyStatusStatistics underFiveYearsOldBodyStatistics;
    private SpiritStatusStatistics spiritStatusStatistics;
    private OralStatusStatistics oralStatusStatistics;
    private VisionStatusStatistics underSevenYearsOldVisionStatusStatistics;
    private VisionStatusStatistics betweenSixAndSevenYearsOldVisionStatusStatistics;
    private OtherIllsStatistics otherIllsStatistics;

    public BodyStatusStatistics getUnderSevenYearsOldBodyStatistics() {
        return underSevenYearsOldBodyStatistics;
    }

    public void setUnderSevenYearsOldBodyStatistics(BodyStatusStatistics underSevenYearsOldBodyStatistics) {
        this.underSevenYearsOldBodyStatistics = underSevenYearsOldBodyStatistics;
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

    public VisionStatusStatistics getUnderSevenYearsOldVisionStatusStatistics() {
        return underSevenYearsOldVisionStatusStatistics;
    }

    public void setUnderSevenYearsOldVisionStatusStatistics(VisionStatusStatistics underSevenYearsOldVisionStatusStatistics) {
        this.underSevenYearsOldVisionStatusStatistics = underSevenYearsOldVisionStatusStatistics;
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
                ", underSevenYearsOldBodyStatistics=" + underSevenYearsOldBodyStatistics +
                ", underFiveYearsOldBodyStatistics=" + underFiveYearsOldBodyStatistics +
                ", spiritStatusStatistics=" + spiritStatusStatistics +
                ", oralStatusStatistics=" + oralStatusStatistics +
                ", underSevenYearsOldVisionStatusStatistics=" + underSevenYearsOldVisionStatusStatistics +
                ", underFiveYearsOldVisionStatusStatistics=" + betweenSixAndSevenYearsOldVisionStatusStatistics +
                ", otherIllsStatistics=" + otherIllsStatistics +
                '}';
    }
}
