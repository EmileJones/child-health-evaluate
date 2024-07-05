package personal.sun.project.hospital.entity.vo;

public class BasicPhysicalAssessResult {
    private String ageAndHeight;
    private String ageAndWeight;
    private String heightAndWeight;
    private String ageAndHeadCircumference;
    private Integer age;

    public String getAgeAndHeight() {
        return ageAndHeight;
    }

    public void setAgeAndHeight(String ageAndHeight) {
        this.ageAndHeight = ageAndHeight;
    }

    public String getAgeAndWeight() {
        return ageAndWeight;
    }

    public void setAgeAndWeight(String ageAndWeight) {
        this.ageAndWeight = ageAndWeight;
    }

    public String getHeightAndWeight() {
        return heightAndWeight;
    }

    public void setHeightAndWeight(String heightAndWeight) {
        this.heightAndWeight = heightAndWeight;
    }

    public String getAgeAndHeadCircumference() {
        return ageAndHeadCircumference;
    }

    public void setAgeAndHeadCircumference(String ageAndHeadCircumference) {
        this.ageAndHeadCircumference = ageAndHeadCircumference;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "EvaluateResult{" +
                "ageAndHeight='" + ageAndHeight + '\'' +
                ", ageAndWeight='" + ageAndWeight + '\'' +
                ", heightAndWeight='" + heightAndWeight + '\'' +
                ", ageAndHeadCircumference='" + ageAndHeadCircumference + '\'' +
                ", age='" + age + '\'' +
                '}';
    }
}
