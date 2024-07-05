package personal.sun.project.hospital.entity.vo;

public class BasicPhysicalInfo {
    /**
     * 体检日期
     */
    private String inspectDate;
    /**
     * 出生日期
     */
    private String birthday;
    /**
     * 是否是男生
     */
    private Boolean isMale;
    /**
     * 身高
     */
    private Float height;
    /**
     * 体重
     */
    private Float weight;
    /**
     * 头围
     */
    private Float headCircumference;

    public String getInspectDate() {
        return inspectDate;
    }

    public void setInspectDate(String inspectDate) {
        this.inspectDate = inspectDate;
    }

    public String getBirthday() {
        return birthday;
    }

    public void setBirthday(String birthday) {
        this.birthday = birthday;
    }

    public Boolean getMale() {
        return isMale;
    }

    public void setMale(Boolean male) {
        isMale = male;
    }

    public Float getHeight() {
        return height;
    }

    public void setHeight(Float height) {
        this.height = height;
    }

    public Float getWeight() {
        return weight;
    }

    public void setWeight(Float weight) {
        this.weight = weight;
    }

    public Float getHeadCircumference() {
        return headCircumference;
    }

    public void setHeadCircumference(Float headCircumference) {
        this.headCircumference = headCircumference;
    }

    @Override
    public String toString() {
        return "BasicPhysicalInfo{" +
                "inspectDate=" + inspectDate +
                ", birthday='" + birthday + '\'' +
                ", isMale=" + isMale +
                ", height=" + height +
                ", weight=" + weight +
                ", headCircumference=" + headCircumference +
                '}';
    }
}
