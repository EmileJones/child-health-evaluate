package personal.sun.project.hospital.entity.inspect;

import java.util.List;

/**
 * @author sunhongfei
 */
public class ChildInformation {
    /**
     * 用户唯一id
     */
    private Long id;
    /**
     * 身份证
     */
    private String identity;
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
     * 户口所在地
     */
    private String domicile;
    /**
     * 户口
     */
    private Character registration;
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
     * 体检记录（按时间排序，早的在前面）
     */
    private List<InspectInformation> inspectInfos;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getIdentity() {
        return identity;
    }

    public void setIdentity(String identity) {
        this.identity = identity;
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

    public String getDomicile() {
        return domicile;
    }

    public void setDomicile(String domicile) {
        this.domicile = domicile;
    }

    public Character getRegistration() {
        return registration;
    }

    public void setRegistration(Character registration) {
        this.registration = registration;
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

    public List<InspectInformation> getInspectInfos() {
        return inspectInfos;
    }

    public void setInspectInfos(List<InspectInformation> inspectInfos) {
        this.inspectInfos = inspectInfos;
    }

    @Override
    public String toString() {
        return "ChildInformation{" +
                "id=" + id +
                ", identity='" + identity + '\'' +
                ", name='" + name + '\'' +
                ", gender=" + gender +
                ", nationality='" + nationality + '\'' +
                ", domicile='" + domicile + '\'' +
                ", registration=" + registration +
                ", fatherName='" + fatherName + '\'' +
                ", motherName='" + motherName + '\'' +
                ", homeAddress='" + homeAddress + '\'' +
                ", phone='" + phone + '\'' +
                ", inspectInfos=" + inspectInfos +
                '}';
    }
}
