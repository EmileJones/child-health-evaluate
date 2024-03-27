package personal.sun.project.hospital.entity;

public class SpiritStatusStatistics {
    private Long abnormalSpiritNum;

    public Long getAbnormalSpiritNum() {
        return abnormalSpiritNum;
    }

    public void setAbnormalSpiritNum(Long abnormalSpiritNum) {
        this.abnormalSpiritNum = abnormalSpiritNum;
    }

    @Override
    public String toString() {
        return "SpiritStatusStatistics{" +
                "abnormalSpiritNum=" + abnormalSpiritNum +
                '}';
    }
}
