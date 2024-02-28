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

import javax.annotation.PostConstruct;
import java.util.*;

@Service
public class AssessService implements IAssessService {

    @Autowired
    private AssessMath assessMath;

    @Autowired
    private IStandardDataDB standardDataDBInCache;

    @Autowired
    private IChildrenDBService childrenDBService;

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
    }

    @Override
    public List<ChildInformation> assessChildren(List<ChildInformation> childInfoList, InspectType type, Long userId) {
        HashMap<Integer, List<Float>> maleHeightHashMap = standardDataDBInCache.get("身高男1", HashMap.class);
        HashMap<Integer, List<Float>> femaleHeightHashMap = standardDataDBInCache.get("身高女1", HashMap.class);
        HashMap<Integer, List<Float>> maleWeightHashMap = standardDataDBInCache.get("体重男1", HashMap.class);
        HashMap<Integer, List<Float>> femaleWeightHashMap = standardDataDBInCache.get("体重女1", HashMap.class);
        HashMap<Float, List<Float>> maleUniformityHashMap = standardDataDBInCache.get("男2", HashMap.class);
        HashMap<Float, List<Float>> femaleUniformityHashMap = standardDataDBInCache.get("女2", HashMap.class);
        HashMap<Integer, List<Float>> maleBMIUniformityHashMap = standardDataDBInCache.get("男BMI", HashMap.class);
        HashMap<Integer, List<Float>> femaleBMIUniformityHashMap = standardDataDBInCache.get("女BMI", HashMap.class);
        List<Integer> hbHashMap = standardDataDBInCache.get("Hb", List.class);
        if (InspectType.IN_RANGE.equals(type)) {
            childInfoList.forEach(childInfo -> {
                List<InspectInformation> inspectInfos = childInfo.getInspectInfos();
                inspectInfos.forEach(inspectInformation -> inspectInformation.setInspectType(type));
                if (childInfo.getGender() == '男') {
                    inspectInfos.forEach(inspectInfo -> {
                        String assessSpirit = assessMath.spiritAssess(inspectInfo.getSpirit());
                        if (Objects.nonNull(assessSpirit)) {
                            if (Objects.isNull(inspectInfo.getOther()))
                                inspectInfo.setOther(new ArrayList<>());
                            inspectInfo.getOther().add(assessSpirit);
                        }
                        inspectInfo.setAssessResult(new AssessResult());
                        inspectInfo.getAssessResult().setAgeHeight(assessMath.heightAssess(inspectInfo.getAgeMonth(), inspectInfo.getHeight(), maleHeightHashMap));
                        inspectInfo.getAssessResult().setAgeWeight(assessMath.weightAssess(inspectInfo.getAgeMonth(), inspectInfo.getWeight(), maleWeightHashMap));
                        if (inspectInfo.getAgeMonth() < 24)
                            inspectInfo.getAssessResult().setHeightWeight(assessMath.bmiAssess(inspectInfo.getHeight(), inspectInfo.getWeight(), maleUniformityHashMap));
                        else
                            inspectInfo.getAssessResult().setHeightWeight(assessMath.bmiAssess(inspectInfo.getAgeMonth(), inspectInfo.getHeight(), inspectInfo.getWeight(), maleBMIUniformityHashMap));
                        inspectInfo.getAssessResult().setHb(assessMath.hbAssess(inspectInfo.getHb(), hbHashMap));
                        inspectInfo.getAssessResult().setEyesight(assessMath.eyeSightAssess(inspectInfo.getAgeMonth(), inspectInfo.getNakedEyeVisionR(), inspectInfo.getNakedEyeVisionL()));
                        inspectInfo.getAssessResult().setRefraction(assessMath.refractiveAssess(inspectInfo.getAgeMonth(), inspectInfo.getSphR(), inspectInfo.getSphL(), inspectInfo.getCylR(), inspectInfo.getCylL(), inspectInfo.getOther()));
                    });
                } else {
                    inspectInfos.forEach(inspectInfo -> {
                        String assessSpirit = assessMath.spiritAssess(inspectInfo.getSpirit());
                        if (Objects.nonNull(assessSpirit)) {
                            if (Objects.isNull(inspectInfo.getOther()))
                                inspectInfo.setOther(new ArrayList<>());
                            inspectInfo.getOther().add(assessSpirit);
                        }
                        inspectInfo.setAssessResult(new AssessResult());
                        inspectInfo.getAssessResult().setAgeHeight(assessMath.heightAssess(inspectInfo.getAgeMonth(), inspectInfo.getHeight(), femaleHeightHashMap));
                        inspectInfo.getAssessResult().setAgeWeight(assessMath.weightAssess(inspectInfo.getAgeMonth(), inspectInfo.getWeight(), femaleWeightHashMap));
                        inspectInfo.getAssessResult().setHeightWeight(assessMath.bmiAssess(inspectInfo.getHeight(), inspectInfo.getWeight(), femaleUniformityHashMap));
                        if (inspectInfo.getAgeMonth() < 24)
                            inspectInfo.getAssessResult().setHeightWeight(assessMath.bmiAssess(inspectInfo.getHeight(), inspectInfo.getWeight(), femaleUniformityHashMap));
                        else
                            inspectInfo.getAssessResult().setHeightWeight(assessMath.bmiAssess(inspectInfo.getAgeMonth(), inspectInfo.getHeight(), inspectInfo.getWeight(), femaleBMIUniformityHashMap));
                        inspectInfo.getAssessResult().setHb(assessMath.hbAssess(inspectInfo.getHb(), hbHashMap));
                        inspectInfo.getAssessResult().setEyesight(assessMath.eyeSightAssess(inspectInfo.getAgeMonth(), inspectInfo.getNakedEyeVisionR(), inspectInfo.getNakedEyeVisionL()));
                        inspectInfo.getAssessResult().setRefraction(assessMath.refractiveAssess(inspectInfo.getAgeMonth(), inspectInfo.getSphR(), inspectInfo.getSphL(), inspectInfo.getCylR(), inspectInfo.getCylL(), inspectInfo.getOther()));
                    });
                }
            });
        } else {
            childInfoList.forEach(childInfo -> {
                childInfo.getInspectInfos().forEach(inspectInfo -> {
                    inspectInfo.setInspectType(type);
                    inspectInfo.getAssessResult().setHb(assessMath.hbAssess(inspectInfo.getHb(), hbHashMap));
                    inspectInfo.getAssessResult().setRefraction(assessMath.refractiveAssess(inspectInfo.getAgeMonth(), inspectInfo.getSphR(), inspectInfo.getSphL(), inspectInfo.getCylR(), inspectInfo.getCylL(), inspectInfo.getOther()));
                });
            });
        }


        // 存入数据库
        childrenDBService.insertChildren(childInfoList, userId);
        return childInfoList;
    }
}
