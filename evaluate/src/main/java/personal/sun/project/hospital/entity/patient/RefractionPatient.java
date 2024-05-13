package personal.sun.project.hospital.entity.patient;

import org.joda.time.DateTime;

import java.util.Collection;
import java.util.Date;

public class RefractionPatient {
    /**
     * 体检日期
     */
    private DateTime inspectTime;
    /**
     * 年龄（月）
     */
    private Integer ageMonth;
    /**
     * 学校名称
     */
    private String schoolName;
    /**
     * 班级名称
     */
    private String className;
    /**
     * 姓名
     */
    private String name;
    /**
     * 性别
     */
    private Character gender;
    /**
     * 民族
     */
    private String nationality;
    /**
     * 身份证
     */
    private String identity;
    /**
     * 户口所在地
     */
    private String domicile;
    /**
     * 父亲名称
     */
    private String fatherName;
    /**
     * 母亲名称
     */
    private String motherName;
    /**
     * 家庭住址
     */
    private String homeAddress;
    /**
     * 手机号
     */
    private String phone;
    /**
     * 户口
     */
    private Character registration;
    /**
     * 裸眼视力（左）
     */
    private Float nakedEyeVisionL;
    /**
     * 裸眼视力（右）
     */
    private Float nakedEyeVisionR;
    /**
     * 球镜（左）
     */
    private Float sphL;
    /**
     * 球镜（右）
     */
    private Float sphR;
    /**
     * 柱镜（左）
     */
    private Float cylL;
    /**
     * 柱镜（右）
     */
    private Float cylR;
    /**
     * 轴位（左）
     */
    private Integer axisL;
    /**
     * 轴位（右）
     */
    private Integer axisR;
    /**
     * 备注
     */
    private Collection<String> other;
    /**
     * 视力评估
     */
    private Collection<String> eyesight;
    /**
     * 屈光评估
     */
    private Collection<String> refraction;

    public DateTime getInspectTime() {
        return inspectTime;
    }

    public void setInspectTime(DateTime inspectTime) {
        this.inspectTime = inspectTime;
    }

    public Integer getAgeMonth() {
        return ageMonth;
    }

    public void setAgeMonth(Integer ageMonth) {
        this.ageMonth = ageMonth;
    }

    public String getSchoolName() {
        return schoolName;
    }

    public void setSchoolName(String schoolName) {
        this.schoolName = schoolName;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Character getGender() {
        return gender;
    }

    public void setGender(Character gender) {
        this.gender = gender;
    }

    public String getNationality() {
        return nationality;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    public String getIdentity() {
        return identity;
    }

    public void setIdentity(String identity) {
        this.identity = identity;
    }

    public String getDomicile() {
        return domicile;
    }

    public void setDomicile(String domicile) {
        this.domicile = domicile;
    }

    public String getFatherName() {
        return fatherName;
    }

    public void setFatherName(String fatherName) {
        this.fatherName = fatherName;
    }

    public String getMotherName() {
        return motherName;
    }

    public void setMotherName(String motherName) {
        this.motherName = motherName;
    }

    public String getHomeAddress() {
        return homeAddress;
    }

    public void setHomeAddress(String homeAddress) {
        this.homeAddress = homeAddress;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Character getRegistration() {
        return registration;
    }

    public void setRegistration(Character registration) {
        this.registration = registration;
    }

    public Float getNakedEyeVisionL() {
        return nakedEyeVisionL;
    }

    public void setNakedEyeVisionL(Float nakedEyeVisionL) {
        this.nakedEyeVisionL = nakedEyeVisionL;
    }

    public Float getNakedEyeVisionR() {
        return nakedEyeVisionR;
    }

    public void setNakedEyeVisionR(Float nakedEyeVisionR) {
        this.nakedEyeVisionR = nakedEyeVisionR;
    }

    public Float getSphL() {
        return sphL;
    }

    public void setSphL(Float sphL) {
        this.sphL = sphL;
    }

    public Float getSphR() {
        return sphR;
    }

    public void setSphR(Float sphR) {
        this.sphR = sphR;
    }

    public Float getCylL() {
        return cylL;
    }

    public void setCylL(Float cylL) {
        this.cylL = cylL;
    }

    public Float getCylR() {
        return cylR;
    }

    public void setCylR(Float cylR) {
        this.cylR = cylR;
    }

    public Integer getAxisL() {
        return axisL;
    }

    public void setAxisL(Integer axisL) {
        this.axisL = axisL;
    }

    public Integer getAxisR() {
        return axisR;
    }

    public void setAxisR(Integer axisR) {
        this.axisR = axisR;
    }

    public Collection<String> getOther() {
        return other;
    }

    public void setOther(Collection<String> other) {
        this.other = other;
    }

    public Collection<String> getEyesight() {
        return eyesight;
    }

    public void setEyesight(Collection<String> eyesight) {
        this.eyesight = eyesight;
    }

    public Collection<String> getRefraction() {
        return refraction;
    }

    public void setRefraction(Collection<String> refraction) {
        this.refraction = refraction;
    }

    @Override
    public String toString() {
        return "RefractionPatient{" +
                "inspectTime=" + inspectTime +
                ", ageMonth=" + ageMonth +
                ", schoolName='" + schoolName + '\'' +
                ", className='" + className + '\'' +
                ", name='" + name + '\'' +
                ", gender=" + gender +
                ", nationality='" + nationality + '\'' +
                ", identity='" + identity + '\'' +
                ", domicile='" + domicile + '\'' +
                ", fatherName='" + fatherName + '\'' +
                ", motherName='" + motherName + '\'' +
                ", homeAddress='" + homeAddress + '\'' +
                ", phone='" + phone + '\'' +
                ", registration=" + registration +
                ", nakedEyeVisionL=" + nakedEyeVisionL +
                ", nakedEyeVisionR=" + nakedEyeVisionR +
                ", sphL=" + sphL +
                ", sphR=" + sphR +
                ", cylL=" + cylL +
                ", cylR=" + cylR +
                ", axisL=" + axisL +
                ", axisR=" + axisR +
                ", other=" + other +
                ", eyesight=" + eyesight +
                ", refraction=" + refraction +
                '}';
    }
}
