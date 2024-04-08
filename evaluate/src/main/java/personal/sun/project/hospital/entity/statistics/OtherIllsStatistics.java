package personal.sun.project.hospital.entity.statistics;

public class OtherIllsStatistics {
    private Long haveOtherIllsNum;

    public Long getHaveOtherIllsNum() {
        return haveOtherIllsNum;
    }

    public void setHaveOtherIllsNum(Long haveOtherIllsNum) {
        this.haveOtherIllsNum = haveOtherIllsNum;
    }

    @Override
    public String toString() {
        return "OtherIllsStatistics{" +
                "haveOtherIllsNum=" + haveOtherIllsNum +
                '}';
    }
}
