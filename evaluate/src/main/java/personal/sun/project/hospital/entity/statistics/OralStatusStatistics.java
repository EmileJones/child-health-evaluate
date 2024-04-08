package personal.sun.project.hospital.entity.statistics;

public class OralStatusStatistics {
    /**
     * 龋齿数量
     */
    private Long haveDecayedToothNum;
    /**
     * 其他
     */
    private Long otherNum;

    public Long getHaveDecayedToothNum() {
        return haveDecayedToothNum;
    }

    public void setHaveDecayedToothNum(Long haveDecayedToothNum) {
        this.haveDecayedToothNum = haveDecayedToothNum;
    }

    public Long getOtherNum() {
        return otherNum;
    }

    public void setOtherNum(Long otherNum) {
        this.otherNum = otherNum;
    }

    @Override
    public String toString() {
        return "OralStatusStatistics{" +
                "haveDecayedToothNum=" + haveDecayedToothNum +
                ", otherNum=" + otherNum +
                '}';
    }
}
