package personal.sun.project.hospital.entity;

public class Statistics {
    private BodyStatusStatistics underSevenYearsOldBodyStatistics;
    private BodyStatusStatistics underFiveYearsOldBodyStatistics;
    private SpiritStatusStatistics spiritStatusStatistics;
    private OralStatusStatistics oralStatusStatistics;
    private VisionStatusStatistics underSevenYearsOldVisionStatusStatistics;
    private VisionStatusStatistics underFiveYearsOldVisionStatusStatistics;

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

    public VisionStatusStatistics getUnderFiveYearsOldVisionStatusStatistics() {
        return underFiveYearsOldVisionStatusStatistics;
    }

    public void setUnderFiveYearsOldVisionStatusStatistics(VisionStatusStatistics underFiveYearsOldVisionStatusStatistics) {
        this.underFiveYearsOldVisionStatusStatistics = underFiveYearsOldVisionStatusStatistics;
    }

    @Override
    public String toString() {
        return "Statistics{" +
                "underSevenYearsOldBodyStatistics=" + underSevenYearsOldBodyStatistics +
                ", underFiveYearsOldBodyStatistics=" + underFiveYearsOldBodyStatistics +
                ", spiritStatusStatistics=" + spiritStatusStatistics +
                ", oralStatusStatistics=" + oralStatusStatistics +
                ", underSevenYearsOldVisionStatusStatistics=" + underSevenYearsOldVisionStatusStatistics +
                ", underFiveYearsOldVisionStatusStatistics=" + underFiveYearsOldVisionStatusStatistics +
                '}';
    }
}
