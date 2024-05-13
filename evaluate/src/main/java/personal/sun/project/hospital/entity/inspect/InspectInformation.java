package personal.sun.project.hospital.entity.inspect;

import org.joda.time.DateTime;
import personal.sun.project.hospital.enumeration.InspectType;

import java.util.Collection;

/**
 * @author sunhongfei
 */
public class InspectInformation {
    /**
     * 体检数据唯一id
     */
    private Long id;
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
    private Collection<String> spirit;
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
     * 体检时间
     */
    private DateTime inspectTime;
    /**
     * 体检类型
     */
    private InspectType inspectType;
    /**
     * 备注
     */
    private Collection<String> other;
    /**
     * 视力备注
     */
    private Collection<String> eyeSightIlls;
    /**
     * 体检结果
     */
    private AssessResult assessResult;

    /**
     * 录入数据状态
     */
    private UploadStatus uploadStatus;

    public UploadStatus getUploadStatus() {
        return uploadStatus;
    }

    public void setUploadStatus(UploadStatus uploadStatus) {
        this.uploadStatus = uploadStatus;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public Collection<String> getSpirit() {
        return spirit;
    }

    public void setSpirit(Collection<String> spirit) {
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

    public Collection<String> getOralIlls() {
        return oralIlls;
    }

    public void setOralIlls(Collection<String> oralIlls) {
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

    public DateTime getInspectTime() {
        return inspectTime;
    }

    public void setInspectTime(DateTime inspectTime) {
        this.inspectTime = inspectTime;
    }

    public InspectType getInspectType() {
        return inspectType;
    }

    public void setInspectType(InspectType inspectType) {
        this.inspectType = inspectType;
    }

    public Collection<String> getOther() {
        return other;
    }

    public void setOther(Collection<String> other) {
        this.other = other;
    }

    public AssessResult getAssessResult() {
        return assessResult;
    }

    public void setAssessResult(AssessResult assessResult) {
        this.assessResult = assessResult;
    }

    public Collection<String> getEyeSightIlls() {
        return eyeSightIlls;
    }

    public void setEyeSightIlls(Collection<String> eyeSightIlls) {
        this.eyeSightIlls = eyeSightIlls;
    }

    @Override
    public String toString() {
        return "InspectInformation{" +
                "id=" + id +
                ", ageMonth=" + ageMonth +
                ", schoolName='" + schoolName + '\'' +
                ", className='" + className + '\'' +
                ", height=" + height +
                ", weight=" + weight +
                ", hb=" + hb +
                ", spirit=" + spirit +
                ", toothNum=" + toothNum +
                ", decayedToothNum=" + decayedToothNum +
                ", oralIlls=" + oralIlls +
                ", nakedEyeVisionL=" + nakedEyeVisionL +
                ", nakedEyeVisionR=" + nakedEyeVisionR +
                ", sphL=" + sphL +
                ", sphR=" + sphR +
                ", cylL=" + cylL +
                ", cylR=" + cylR +
                ", axisL=" + axisL +
                ", axisR=" + axisR +
                ", inspectTime=" + inspectTime +
                ", inspectType=" + inspectType +
                ", other=" + other +
                ", eyeSightIlls=" + eyeSightIlls +
                ", assessResult=" + assessResult +
                '}';
    }
}
