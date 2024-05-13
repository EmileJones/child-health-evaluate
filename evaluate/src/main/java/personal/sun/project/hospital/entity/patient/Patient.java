package personal.sun.project.hospital.entity.patient;

import org.joda.time.DateTime;

import java.util.Collection;
import java.util.Date;

public class Patient {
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
     * 身高
     */
    private Float height;
    /**
     * 体重
     */
    private Float weight;
    /**
     * 牙齿数量
     */
    private Integer toothNum;
    /**
     * 龋齿数量
     */
    private Integer decayedToothNum;
    /**
     * 口腔病
     */
    private Collection<String> oralIlls;
    /**
     * 心理
     */
    private Collection<String> spirit;
    /**
     * hb
     */
    private Float hb;
    /**
     * 身高评估
     */
    private String ageHeight;
    /**
     * 体重评估
     */
    private String ageWeight;
    /**
     * 匀称度评估
     */
    private String heightWeight;
    /**
     * hb评估
     */
    private String hbEvaluate;
    /**
     * 备注
     */
    private Collection<String> other;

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

    public Integer getToothNum() {
        return toothNum;
    }

    public void setToothNum(Integer toothNum) {
        this.toothNum = toothNum;
    }

    public Integer getDecayedToothNum() {
        return decayedToothNum;
    }

    public void setDecayedToothNum(Integer decayedToothNum) {
        this.decayedToothNum = decayedToothNum;
    }

    public Collection<String> getOralIlls() {
        return oralIlls;
    }

    public void setOralIlls(Collection<String> oralIlls) {
        this.oralIlls = oralIlls;
    }

    public Collection<String> getSpirit() {
        return spirit;
    }

    public void setSpirit(Collection<String> spirit) {
        this.spirit = spirit;
    }

    public Float getHb() {
        return hb;
    }

    public void setHb(Float hb) {
        this.hb = hb;
    }

    public String getAgeHeight() {
        return ageHeight;
    }

    public void setAgeHeight(String ageHeight) {
        this.ageHeight = ageHeight;
    }

    public String getAgeWeight() {
        return ageWeight;
    }

    public void setAgeWeight(String ageWeight) {
        this.ageWeight = ageWeight;
    }

    public String getHeightWeight() {
        return heightWeight;
    }

    public void setHeightWeight(String heightWeight) {
        this.heightWeight = heightWeight;
    }

    public String getHbEvaluate() {
        return hbEvaluate;
    }

    public void setHbEvaluate(String hbEvaluate) {
        this.hbEvaluate = hbEvaluate;
    }

    public Collection<String> getOther() {
        return other;
    }

    public void setOther(Collection<String> other) {
        this.other = other;
    }

    @Override
    public String toString() {
        return "Patient{" +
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
                ", height=" + height +
                ", weight=" + weight +
                ", toothNum=" + toothNum +
                ", decayedToothNum=" + decayedToothNum +
                ", oralIlls=" + oralIlls +
                ", spirit=" + spirit +
                ", hb=" + hb +
                ", ageHeight='" + ageHeight + '\'' +
                ", ageWeight='" + ageWeight + '\'' +
                ", heightWeight='" + heightWeight + '\'' +
                ", hbEvaluate='" + hbEvaluate + '\'' +
                ", other=" + other +
                '}';
    }
}
