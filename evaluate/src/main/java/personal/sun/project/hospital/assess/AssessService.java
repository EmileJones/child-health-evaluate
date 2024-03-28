package personal.sun.project.hospital.assess;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import personal.sun.project.hospital.assess.math.AssessMath;
import personal.sun.project.hospital.assess.standarddata.*;
import personal.sun.project.hospital.assess.standarddata.reader.*;
import personal.sun.project.hospital.entity.AssessResult;
import personal.sun.project.hospital.entity.ChildInformation;
import personal.sun.project.hospital.entity.InspectInformation;
import personal.sun.project.hospital.enumeration.InspectType;
import personal.sun.project.hospital.service.IAssessService;
import personal.sun.project.hospital.service.IChildrenDBService;
import personal.sun.utils.DateUtil;

import javax.annotation.PostConstruct;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class AssessService implements IAssessService {

    @Autowired
    private AssessMath assessMath;

    @Autowired
    private IStandardDataDB standardDataDBInCache;

    @Autowired
    private IChildrenDBService childrenDBService;

    private HashMap<Integer, List<Float>> maleHeightHashMap;
    private HashMap<Integer, List<Float>> femaleHeightHashMap;
    private HashMap<Integer, List<Float>> maleWeightHashMap;
    private HashMap<Integer, List<Float>> femaleWeightHashMap;
    private HashMap<Float, List<Float>> maleUniformityHashMap;
    private HashMap<Float, List<Float>> femaleUniformityHashMap;
    private HashMap<Integer, List<Float>> maleBMIUniformityHashMap;
    private HashMap<Integer, List<Float>> femaleBMIUniformityHashMap;
    private List<Integer> hbHashMap;

    @PostConstruct
    public void register() {
        standardDataDBInCache.register("身高男1", "男1", new HeightAssessStandardFileReader());
        standardDataDBInCache.register("身高女1", "女1", new HeightAssessStandardFileReader());
        standardDataDBInCache.register("体重男1", "男1", new WeightAssessStandardFileReader());
        standardDataDBInCache.register("体重女1", "女1", new WeightAssessStandardFileReader());
        standardDataDBInCache.register("男2", "男2", new BMIAssessStandardFileReader());
        standardDataDBInCache.register("女2", "女2", new BMIAssessStandardFileReader());
        standardDataDBInCache.register("男BMI", "男BMI", new BMIAgeGreaterThanAssessStandardFileReader());
        standardDataDBInCache.register("女BMI", "女BMI", new BMIAgeGreaterThanAssessStandardFileReader());
        standardDataDBInCache.register("Hb", "Hb", new HbAssessStandardFileReader());
        standardDataDBInCache.register("eyeSight", "视力", new EyeSightAssessStandardFileReader());

        maleHeightHashMap = standardDataDBInCache.get("身高男1", HashMap.class);
        femaleHeightHashMap = standardDataDBInCache.get("身高女1", HashMap.class);
        maleWeightHashMap = standardDataDBInCache.get("体重男1", HashMap.class);
        femaleWeightHashMap = standardDataDBInCache.get("体重女1", HashMap.class);
        maleUniformityHashMap = standardDataDBInCache.get("男2", HashMap.class);
        femaleUniformityHashMap = standardDataDBInCache.get("女2", HashMap.class);
        maleBMIUniformityHashMap = standardDataDBInCache.get("男BMI", HashMap.class);
        femaleBMIUniformityHashMap = standardDataDBInCache.get("女BMI", HashMap.class);
        hbHashMap = standardDataDBInCache.get("Hb", List.class);
    }

    @Override
    public List<ChildInformation> assessChildren(List<ChildInformation> childInfoList, Long userId) {
        if (childInfoList.isEmpty()) return new ArrayList<>();
        Date nowYear = childInfoList.get(0).getInspectInfos().get(0).getInspectTime();
        Map<String, ChildInformation> lastYearData = childrenDBService.getAllDataOfChildrenByYear(DateUtil.getYear(nowYear) - 1, userId).stream().collect(Collectors.toMap(ChildInformation::getIdentity, child -> child));

        childInfoList.forEach(childInfo -> assess(childInfo, lastYearData.get(childInfo.getIdentity())));

        // 存入数据库
        childrenDBService.insertChildren(childInfoList, userId);
        return childInfoList;
    }

    private void assess(ChildInformation now, ChildInformation lastYear) {
        if (now.getGender() == '男') {
            assessMale(now, lastYear);
            return;
        }
        if (now.getGender() == '女') {
            assessFemale(now, lastYear);
            return;
        }
        throw new IllegalArgumentException("未知的性别");
    }

    private void assessMale(ChildInformation now, ChildInformation lastYear) {
        now.getInspectInfos().forEach(inspectInfo -> {
            inspectInfo.setAssessResult(new AssessResult());
            Float lastYearHeight = null;
            if (Objects.nonNull(lastYear)) lastYearHeight = lastYear.getInspectInfos().get(0).getHeight();

            switch (inspectInfo.getInspectType()) {
                case PREVIEW_INSPECT -> {
                    inspectInfo.getAssessResult().setRefraction(assessMath.refractiveAssess(inspectInfo.getAgeMonth(), inspectInfo.getSphR(), inspectInfo.getSphL(), inspectInfo.getCylR(), inspectInfo.getCylL(), inspectInfo.getEyeSightIlls()));
                }
                case NOT_IN_RANGE -> {
                    inspectInfo.getAssessResult().setEyesight(assessMath.eyeSightAssess(inspectInfo.getAgeMonth(), inspectInfo.getNakedEyeVisionR(), inspectInfo.getNakedEyeVisionL(), inspectInfo.getEyeSightIlls()));
                    inspectInfo.getAssessResult().setRefraction(assessMath.refractiveAssess(inspectInfo.getAgeMonth(), inspectInfo.getSphR(), inspectInfo.getSphL(), inspectInfo.getCylR(), inspectInfo.getCylL(), inspectInfo.getEyeSightIlls()));
                }
                case IN_RANGE -> {
                    inspectInfo.getAssessResult().setAgeHeight(assessMath.heightAssess(inspectInfo.getAgeMonth(), inspectInfo.getHeight(), lastYearHeight, maleHeightHashMap));
                    inspectInfo.getAssessResult().setAgeWeight(assessMath.weightAssess(inspectInfo.getAgeMonth(), inspectInfo.getWeight(), maleWeightHashMap));
                    if (inspectInfo.getAgeMonth() < 24)
                        inspectInfo.getAssessResult().setHeightWeight(assessMath.bmiAssess(inspectInfo.getHeight(), inspectInfo.getWeight(), maleUniformityHashMap));
                    else
                        inspectInfo.getAssessResult().setHeightWeight(assessMath.bmiAssess(inspectInfo.getAgeMonth(), inspectInfo.getHeight(), inspectInfo.getWeight(), maleBMIUniformityHashMap));
                    inspectInfo.getAssessResult().setHb(assessMath.hbAssess(inspectInfo.getHb(), hbHashMap));
                    inspectInfo.getAssessResult().setEyesight(assessMath.eyeSightAssess(inspectInfo.getAgeMonth(), inspectInfo.getNakedEyeVisionR(), inspectInfo.getNakedEyeVisionL(), inspectInfo.getEyeSightIlls()));
                    inspectInfo.getAssessResult().setRefraction(assessMath.refractiveAssess(inspectInfo.getAgeMonth(), inspectInfo.getSphR(), inspectInfo.getSphL(), inspectInfo.getCylR(), inspectInfo.getCylL(), inspectInfo.getEyeSightIlls()));
                }
                default -> throw new IllegalArgumentException("未知的体检类型");
            }
        });
    }


    private void assessFemale(ChildInformation now, ChildInformation lastYear) {
        now.getInspectInfos().forEach(inspectInfo -> {
            inspectInfo.setAssessResult(new AssessResult());
            Float lastYearHeight = null;
            if (Objects.nonNull(lastYear)) lastYearHeight = lastYear.getInspectInfos().get(0).getHeight();

            switch (inspectInfo.getInspectType()) {
                case PREVIEW_INSPECT -> {
                    inspectInfo.getAssessResult().setRefraction(assessMath.refractiveAssess(inspectInfo.getAgeMonth(), inspectInfo.getSphR(), inspectInfo.getSphL(), inspectInfo.getCylR(), inspectInfo.getCylL(), inspectInfo.getEyeSightIlls()));
                }
                case NOT_IN_RANGE -> {
                    inspectInfo.getAssessResult().setEyesight(assessMath.eyeSightAssess(inspectInfo.getAgeMonth(), inspectInfo.getNakedEyeVisionR(), inspectInfo.getNakedEyeVisionL(), inspectInfo.getEyeSightIlls()));
                    inspectInfo.getAssessResult().setRefraction(assessMath.refractiveAssess(inspectInfo.getAgeMonth(), inspectInfo.getSphR(), inspectInfo.getSphL(), inspectInfo.getCylR(), inspectInfo.getCylL(), inspectInfo.getEyeSightIlls()));
                }
                case IN_RANGE -> {
                    inspectInfo.getAssessResult().setAgeHeight(assessMath.heightAssess(inspectInfo.getAgeMonth(), inspectInfo.getHeight(), lastYearHeight, femaleHeightHashMap));
                    inspectInfo.getAssessResult().setAgeWeight(assessMath.weightAssess(inspectInfo.getAgeMonth(), inspectInfo.getWeight(), femaleWeightHashMap));
                    if (inspectInfo.getAgeMonth() < 24)
                        inspectInfo.getAssessResult().setHeightWeight(assessMath.bmiAssess(inspectInfo.getHeight(), inspectInfo.getWeight(), femaleUniformityHashMap));
                    else
                        inspectInfo.getAssessResult().setHeightWeight(assessMath.bmiAssess(inspectInfo.getAgeMonth(), inspectInfo.getHeight(), inspectInfo.getWeight(), femaleBMIUniformityHashMap));
                    inspectInfo.getAssessResult().setHb(assessMath.hbAssess(inspectInfo.getHb(), hbHashMap));
                    inspectInfo.getAssessResult().setEyesight(assessMath.eyeSightAssess(inspectInfo.getAgeMonth(), inspectInfo.getNakedEyeVisionR(), inspectInfo.getNakedEyeVisionL(), inspectInfo.getEyeSightIlls()));
                    inspectInfo.getAssessResult().setRefraction(assessMath.refractiveAssess(inspectInfo.getAgeMonth(), inspectInfo.getSphR(), inspectInfo.getSphL(), inspectInfo.getCylR(), inspectInfo.getCylL(), inspectInfo.getEyeSightIlls()));
                }
                default -> throw new IllegalArgumentException("未知的体检类型");
            }
        });
    }
}
