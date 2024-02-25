package personal.sun.project.hospital.mysqldb.entity;

import org.apache.ibatis.annotations.Mapper;
import personal.sun.project.hospital.enumeration.InspectType;

import java.util.Date;

/**
 * @author sunhongfei
 */
@Mapper
public class InspectInfo {
    /**
     * 体检数据唯一id
     */
    private Long id;
    /**
     * 儿童id
     */
    private Long childId;
    /**
     * 儿童身份证
     */
    private String childIdentity;
    /**
     * 用户id
     */
    private Long userId;
    /**
     * 年龄（月）
     */
    private Integer age;
    /**
     * 学校名称
     */
    private String schoolName;
    /**
     * 班级名称
     */
    private String className;
    /**
     * 身高
     */
    private Float height;
    /**
     * 体重
     */
    private Float weight;
    /**
     * hb
     */
    private Float hb;
    /**
     * 心理
     */
    private String spirit;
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
    private String oralIlls;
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
     * 其他
     */
    private String other;
    /**
     * 体检时间
     */
    private Date inspectTime;
    /**
     * 体检类型（所管，其他，入托）
     */
    private InspectType inspectType;
    /**
     * 是否远视储备不足（左）
     */
    private Boolean isHrdL;
    /**
     * 是否远视储备不足（右）
     */
    private Boolean isHrdR;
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
     * 视力评估
     */
    private String eyesight;
    /**
     * 屈光评估
     */
    private String refraction;

    public String getChildIdentity() {
        return childIdentity;
    }

    public void setChildIdentity(String childIdentity) {
        this.childIdentity = childIdentity;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getChildId() {
        return childId;
    }

    public void setChildId(Long childId) {
        this.childId = childId;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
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

    public Float getHb() {
        return hb;
    }

    public void setHb(Float hb) {
        this.hb = hb;
    }

    public String getSpirit() {
        return spirit;
    }

    public void setSpirit(String spirit) {
        this.spirit = spirit;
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

    public String getOralIlls() {
        return oralIlls;
    }

    public void setOralIlls(String oralIlls) {
        this.oralIlls = oralIlls;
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

    public Date getInspectTime() {
        return inspectTime;
    }

    public void setInspectTime(Date inspectTime) {
        this.inspectTime = inspectTime;
    }

    public InspectType getInspectType() {
        return inspectType;
    }

    public void setInspectType(InspectType inspectType) {
        this.inspectType = inspectType;
    }

    public Boolean isHrdL() {
        return isHrdL;
    }

    public void setHrdL(Boolean hrdL) {
        isHrdL = hrdL;
    }

    public Boolean isHrdR() {
        return isHrdR;
    }

    public void setHrdR(Boolean hrdR) {
        isHrdR = hrdR;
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

    public String getEyesight() {
        return eyesight;
    }

    public void setEyesight(String eyesight) {
        this.eyesight = eyesight;
    }

    public String getRefraction() {
        return refraction;
    }

    public void setRefraction(String refraction) {
        this.refraction = refraction;
    }

    public String getOther() {
        return other;
    }

    public void setOther(String other) {
        this.other = other;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Boolean getHrdL() {
        return isHrdL;
    }

    public Boolean getHrdR() {
        return isHrdR;
    }

    @Override
    public String toString() {
        return "InspectInfo{" +
                "id=" + id +
                ", childId=" + childId +
                ", childIdentity='" + childIdentity + '\'' +
                ", userId=" + userId +
                ", age='" + age + '\'' +
                ", schoolName='" + schoolName + '\'' +
                ", className='" + className + '\'' +
                ", height=" + height +
                ", weight=" + weight +
                ", hb=" + hb +
                ", spirit='" + spirit + '\'' +
                ", toothNum=" + toothNum +
                ", decayedToothNum=" + decayedToothNum +
                ", oralIlls='" + oralIlls + '\'' +
                ", nakedEyeVisionL=" + nakedEyeVisionL +
                ", nakedEyeVisionR=" + nakedEyeVisionR +
                ", sphL=" + sphL +
                ", sphR=" + sphR +
                ", cylL=" + cylL +
                ", cylR=" + cylR +
                ", axisL=" + axisL +
                ", axisR=" + axisR +
                ", other='" + other + '\'' +
                ", inspectTime=" + inspectTime +
                ", inspectType=" + inspectType +
                ", isHrdL=" + isHrdL +
                ", isHrdR=" + isHrdR +
                ", ageHeight='" + ageHeight + '\'' +
                ", ageWeight='" + ageWeight + '\'' +
                ", heightWeight='" + heightWeight + '\'' +
                ", hbEvaluate='" + hbEvaluate + '\'' +
                ", eyesight='" + eyesight + '\'' +
                ", refraction='" + refraction + '\'' +
                '}';
    }
}
