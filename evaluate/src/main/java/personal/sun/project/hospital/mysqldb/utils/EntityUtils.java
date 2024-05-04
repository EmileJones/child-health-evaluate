package personal.sun.project.hospital.mysqldb.utils;

import org.apache.commons.math3.util.Pair;
import org.joda.time.DateTime;
import personal.sun.project.hospital.entity.inspect.AssessResult;
import personal.sun.project.hospital.entity.inspect.ChildInformation;
import personal.sun.project.hospital.entity.inspect.InspectInformation;
import personal.sun.project.hospital.mysqldb.entity.ChildInfo;
import personal.sun.project.hospital.mysqldb.entity.InspectInfo;

import java.util.*;
import java.util.stream.Collectors;

public class EntityUtils {

    public static InspectInfo copyAssessResult(InspectInfo origin, InspectInfo target) {
        target.setHbEvaluate(origin.getHbEvaluate());
        target.setAgeWeight(origin.getAgeWeight());
        target.setAgeHeight(origin.getAgeHeight());
        target.setHeightWeight(origin.getHeightWeight());
        target.setRefraction(origin.getRefraction());
        target.setEyesight(origin.getEyesight());
        target.setOther(origin.getOther());
        return target;
    }

    public static ChildInfo extractDiffChildInfoAttributeExceptId(ChildInfo oldDatum, ChildInfo newDatum) {
        ChildInfo childInfo = new ChildInfo();
        childInfo.setId(oldDatum.getId());
        if (!Objects.equals(oldDatum.getDomicile(), newDatum.getDomicile()))
            childInfo.setDomicile(newDatum.getDomicile());
        if (!Objects.equals(oldDatum.getFatherName(), newDatum.getFatherName()))
            childInfo.setFatherName(newDatum.getFatherName());
        if (!Objects.equals(oldDatum.getMotherName(), newDatum.getMotherName()))
            childInfo.setMotherName(newDatum.getMotherName());
        if (!Objects.equals(oldDatum.getPhone(), newDatum.getPhone()))
            childInfo.setPhone(newDatum.getPhone());
        if (!Objects.equals(oldDatum.getHomeAddress(), newDatum.getHomeAddress()))
            childInfo.setHomeAddress(newDatum.getHomeAddress());
        if (!Objects.equals(oldDatum.getNationality(), newDatum.getNationality()))
            childInfo.setNationality(newDatum.getNationality());
        if (!Objects.equals(oldDatum.getRegistration(), newDatum.getRegistration()))
            childInfo.setRegistration(newDatum.getRegistration());
        return childInfo;
    }

    public static InspectInfo extractNotExistedInspectInfoAttributeInDB(InspectInfo oldDatum, InspectInfo newDatum) {
        if (Objects.nonNull(oldDatum.getOther()) && oldDatum.getOther().contains("未参加体检")){
            InspectInfo clone = newDatum.clone();
            clone.setId(oldDatum.getId());
            clone.setChildIdentity(null);
            clone.setClassName(null);
            clone.setSchoolName(null);
            clone.setInspectType(null);
            return clone;
        }

        InspectInfo inspectInfo = new InspectInfo();
        inspectInfo.setId(oldDatum.getId());
        if (Objects.isNull(oldDatum.getChildIdentity()))
            inspectInfo.setChildIdentity(newDatum.getChildIdentity());
        if (Objects.isNull(oldDatum.getInspectTime()))
            inspectInfo.setInspectTime(newDatum.getInspectTime());
        if (Objects.isNull(oldDatum.getClassName()))
            inspectInfo.setClassName(newDatum.getClassName());
        if (Objects.isNull(oldDatum.getSchoolName()))
            inspectInfo.setSchoolName(newDatum.getSchoolName());
        if (Objects.isNull(oldDatum.getAge()))
            inspectInfo.setAge(newDatum.getAge());
        if (Objects.isNull(oldDatum.getHb()))
            inspectInfo.setHb(newDatum.getHb());
        if (Objects.isNull(oldDatum.getHeight()))
            inspectInfo.setHeight(newDatum.getHeight());
        if (Objects.isNull(oldDatum.getWeight()))
            inspectInfo.setWeight(newDatum.getWeight());
        if (Objects.isNull(oldDatum.getAxisL()))
            inspectInfo.setAxisL(newDatum.getAxisL());
        if (Objects.isNull(oldDatum.getAxisR()))
            inspectInfo.setAxisR(newDatum.getAxisR());
        if (Objects.isNull(oldDatum.getCylL()))
            inspectInfo.setCylL(newDatum.getCylL());
        if (Objects.isNull(oldDatum.getCylR()))
            inspectInfo.setCylR(newDatum.getCylR());
        if (Objects.isNull(oldDatum.getSphL()))
            inspectInfo.setSphL(newDatum.getSphL());
        if (Objects.isNull(oldDatum.getSphR()))
            inspectInfo.setSphR(newDatum.getSphR());
        if (Objects.isNull(oldDatum.getNakedEyeVisionL()))
            inspectInfo.setNakedEyeVisionL(newDatum.getNakedEyeVisionL());
        if (Objects.isNull(oldDatum.getNakedEyeVisionR()))
            inspectInfo.setNakedEyeVisionR(newDatum.getNakedEyeVisionR());
        if (Objects.isNull(oldDatum.getToothNum()))
            inspectInfo.setToothNum(newDatum.getToothNum());
        if (Objects.isNull(oldDatum.getDecayedToothNum()))
            inspectInfo.setDecayedToothNum(newDatum.getDecayedToothNum());
        if (Objects.isNull(oldDatum.getOralIlls()))
            inspectInfo.setOralIlls(newDatum.getOralIlls());
        if (Objects.isNull(oldDatum.getSpirit()))
            inspectInfo.setSpirit(newDatum.getSpirit());
        if (Objects.isNull(oldDatum.getAgeHeight()))
            inspectInfo.setAgeHeight(newDatum.getAgeHeight());
        if (Objects.isNull(oldDatum.getAgeWeight()))
            inspectInfo.setAgeWeight(newDatum.getAgeWeight());
        if (Objects.isNull(oldDatum.getHeightWeight()))
            inspectInfo.setHeightWeight(newDatum.getHeightWeight());
        if (Objects.isNull(oldDatum.getHbEvaluate()))
            inspectInfo.setHbEvaluate(newDatum.getHbEvaluate());
        if (Objects.isNull(oldDatum.getEyesight()))
            inspectInfo.setEyesight(newDatum.getEyesight());
        if (Objects.isNull(oldDatum.getRefraction()))
            inspectInfo.setRefraction(newDatum.getRefraction());
        if (Objects.isNull(oldDatum.getOther()))
            inspectInfo.setOther(newDatum.getOther());
        if (Objects.isNull(oldDatum.getEyeSightIlls()))
            inspectInfo.setEyeSightIlls(oldDatum.getEyeSightIlls());
        return inspectInfo;
    }


    public static Pair<ChildInfo, List<InspectInfo>> separateChildInformationToChildInfoAndInspectInfo(ChildInformation information) {
        ChildInfo childInfo = extractChildInfoFromChildInformation(information);
        List<InspectInfo> inspectInfos = extractInspectInfoFromChildInformation(information);
        return Pair.create(childInfo, inspectInfos);
    }

    public static ChildInformation assembleChildInfoAndInspectInfoToChildInformation(ChildInfo childInfo, List<InspectInfo> inspectInfos) {
        if (childInfo == null || inspectInfos == null || inspectInfos.isEmpty())
            return null;
        ChildInformation childInformation = new ChildInformation();
        childInformation.setId(childInfo.getId());
        childInformation.setIdentity(childInfo.getIdentity());
        childInformation.setName(childInfo.getName());
        childInformation.setNationality(childInfo.getNationality());
        childInformation.setPhone(childInfo.getPhone());
        childInformation.setHomeAddress(childInfo.getHomeAddress());
        childInformation.setFatherName(childInfo.getFatherName());
        childInformation.setMotherName(childInfo.getMotherName());
        childInformation.setGender(childInfo.getGender());
        childInformation.setRegistration(childInfo.getRegistration());
        childInformation.setDomicile(childInfo.getDomicile());
        List<InspectInformation> inspectInformationList = inspectInfos
                .stream()
                .map(inspectInfo -> {
                    InspectInformation inspectInformation = new InspectInformation();
                    inspectInformation.setId(inspectInfo.getId());
                    inspectInformation.setInspectTime(new DateTime(inspectInfo.getInspectTime()));
                    inspectInformation.setClassName(inspectInfo.getClassName());
                    inspectInformation.setSchoolName(inspectInfo.getSchoolName());
                    inspectInformation.setAgeMonth(inspectInfo.getAge());
                    inspectInformation.setHb(inspectInfo.getHb());
                    inspectInformation.setHeight(inspectInfo.getHeight());
                    inspectInformation.setWeight(inspectInfo.getWeight());
                    inspectInformation.setAxisL(inspectInfo.getAxisL());
                    inspectInformation.setAxisR(inspectInfo.getAxisR());
                    inspectInformation.setCylL(inspectInfo.getCylL());
                    inspectInformation.setCylR(inspectInfo.getCylR());
                    inspectInformation.setSphL(inspectInfo.getSphL());
                    inspectInformation.setSphR(inspectInfo.getSphR());
                    inspectInformation.setNakedEyeVisionL(inspectInfo.getNakedEyeVisionL());
                    inspectInformation.setNakedEyeVisionR(inspectInfo.getNakedEyeVisionR());
                    inspectInformation.setToothNum(inspectInfo.getToothNum());
                    inspectInformation.setDecayedToothNum(inspectInfo.getDecayedToothNum());
                    if (Objects.nonNull(inspectInfo.getOralIlls()))
                        inspectInformation.setOralIlls(Arrays.stream(inspectInfo.getOralIlls().split(",")).collect(Collectors.toSet()));
                    if (Objects.nonNull(inspectInfo.getSpirit()))
                        inspectInformation.setSpirit(Arrays.stream(inspectInfo.getSpirit().split(",")).collect(Collectors.toSet()));
                    if (Objects.nonNull(inspectInfo.getOther()))
                        inspectInformation.setOther(Arrays.stream(inspectInfo.getOther().split(",")).collect(Collectors.toSet()));
                    if (Objects.nonNull(inspectInfo.getEyeSightIlls()))
                        inspectInformation.setEyeSightIlls(Arrays.stream(inspectInfo.getEyeSightIlls().split(",")).collect(Collectors.toSet()));
                    inspectInformation.setInspectType(inspectInfo.getInspectType());
                    AssessResult assessResult = new AssessResult();
                    assessResult.setAgeHeight(inspectInfo.getAgeHeight());
                    assessResult.setAgeWeight(inspectInfo.getAgeWeight());
                    assessResult.setHeightWeight(inspectInfo.getHeightWeight());
                    assessResult.setHb(inspectInfo.getHbEvaluate());
                    if (Objects.nonNull(inspectInfo.getEyesight()))
                        assessResult.setEyesight(Arrays.stream(inspectInfo.getEyesight().split(",")).collect(Collectors.toSet()));
                    if (Objects.nonNull(inspectInfo.getRefraction()))
                        assessResult.setRefraction(Arrays.stream(inspectInfo.getRefraction().split(",")).collect(Collectors.toSet()));
                    inspectInformation.setAssessResult(assessResult);
                    return inspectInformation;
                }).toList();
        childInformation.setInspectInfos(inspectInformationList);
        return childInformation;
    }

    public static boolean isEmptyExceptId(ChildInfo childInfo) {
        if (Objects.nonNull(childInfo.getDomicile()))
            return false;
        if (Objects.nonNull(childInfo.getFatherName()))
            return false;
        if (Objects.nonNull(childInfo.getMotherName()))
            return false;
        if (Objects.nonNull(childInfo.getPhone()))
            return false;
        if (Objects.nonNull(childInfo.getHomeAddress()))
            return false;
        if (Objects.nonNull(childInfo.getNationality()))
            return false;
        if (Objects.nonNull(childInfo.getRegistration()))
            return false;
        return true;
    }

    public static boolean isEmptyExceptId(InspectInfo datum) {
        if (Objects.nonNull(datum.getChildIdentity())) return false;
        if (Objects.nonNull(datum.getInspectTime())) return false;
        if (Objects.nonNull(datum.getClassName())) return false;
        if (Objects.nonNull(datum.getSchoolName())) return false;
        if (Objects.nonNull(datum.getAge())) return false;
        if (Objects.nonNull(datum.getHb())) return false;
        if (Objects.nonNull(datum.getHeight())) return false;
        if (Objects.nonNull(datum.getWeight())) return false;
        if (Objects.nonNull(datum.getAxisL())) return false;
        if (Objects.nonNull(datum.getAxisR())) return false;
        if (Objects.nonNull(datum.getCylL())) return false;
        if (Objects.nonNull(datum.getCylR())) return false;
        if (Objects.nonNull(datum.getSphL())) return false;
        if (Objects.nonNull(datum.getSphR())) return false;
        if (Objects.nonNull(datum.getNakedEyeVisionL())) return false;
        if (Objects.nonNull(datum.getNakedEyeVisionR())) return false;
        if (Objects.nonNull(datum.getToothNum())) return false;
        if (Objects.nonNull(datum.getDecayedToothNum())) return false;
        if (Objects.nonNull(datum.getOralIlls())) return false;
        if (Objects.nonNull(datum.getSpirit())) return false;
        if (Objects.nonNull(datum.getAgeHeight())) return false;
        if (Objects.nonNull(datum.getAgeWeight())) return false;
        if (Objects.nonNull(datum.getHeightWeight())) return false;
        if (Objects.nonNull(datum.getHbEvaluate())) return false;
        if (Objects.nonNull(datum.getEyesight())) return false;
        if (Objects.nonNull(datum.getRefraction())) return false;
        if (Objects.nonNull(datum.getOther())) return false;
        if (Objects.nonNull(datum.getInspectType())) return false;
        return true;
    }

    private static ChildInfo extractChildInfoFromChildInformation(ChildInformation childInformation) {
        ChildInfo childInfo = new ChildInfo();
        childInfo.setId(childInformation.getId());
        childInfo.setIdentity(childInformation.getIdentity());
        childInfo.setRegistration(childInformation.getRegistration());
        childInfo.setName(childInformation.getName());
        childInfo.setNationality(childInformation.getNationality());
        childInfo.setPhone(childInformation.getPhone());
        childInfo.setHomeAddress(childInformation.getHomeAddress());
        childInfo.setFatherName(childInformation.getFatherName());
        childInfo.setMotherName(childInformation.getMotherName());
        childInfo.setGender(childInformation.getGender());
        childInfo.setDomicile(childInformation.getDomicile());
        return childInfo;
    }

    private static List<InspectInfo> extractInspectInfoFromChildInformation(ChildInformation childInformation) {
        if (Objects.isNull(childInformation.getInspectInfos()))
            return new ArrayList<>();
        return childInformation.getInspectInfos()
                .stream()
                .map(inspectInformation -> {
                    InspectInfo inspectInfo = new InspectInfo();
                    inspectInfo.setId(inspectInformation.getId());
                    inspectInfo.setChildIdentity(childInformation.getIdentity());
                    inspectInfo.setChildId(childInformation.getId());
                    inspectInfo.setInspectTime(inspectInformation.getInspectTime().toDate());
                    inspectInfo.setClassName(inspectInformation.getClassName());
                    inspectInfo.setSchoolName(inspectInformation.getSchoolName());
                    inspectInfo.setAge(inspectInformation.getAgeMonth());
                    inspectInfo.setHb(inspectInformation.getHb());
                    inspectInfo.setHeight(inspectInformation.getHeight());
                    inspectInfo.setWeight(inspectInformation.getWeight());
                    inspectInfo.setAxisL(inspectInformation.getAxisL());
                    inspectInfo.setAxisR(inspectInformation.getAxisR());
                    inspectInfo.setCylL(inspectInformation.getCylL());
                    inspectInfo.setCylR(inspectInformation.getCylR());
                    inspectInfo.setSphL(inspectInformation.getSphL());
                    inspectInfo.setSphR(inspectInformation.getSphR());
                    inspectInfo.setNakedEyeVisionL(inspectInformation.getNakedEyeVisionL());
                    inspectInfo.setNakedEyeVisionR(inspectInformation.getNakedEyeVisionR());
                    inspectInfo.setToothNum(inspectInformation.getToothNum());
                    inspectInfo.setDecayedToothNum(inspectInformation.getDecayedToothNum());
                    if (Objects.nonNull(inspectInformation.getOralIlls()))
                        inspectInfo.setOralIlls(String.join(",", inspectInformation.getOralIlls()));
                    if (Objects.nonNull(inspectInformation.getSpirit()))
                        inspectInfo.setSpirit(String.join(",", inspectInformation.getSpirit()));
                    if (Objects.nonNull(inspectInformation.getOther()))
                        inspectInfo.setOther(String.join(",", inspectInformation.getOther()));
                    if (Objects.nonNull(inspectInformation.getEyeSightIlls()))
                        inspectInfo.setEyeSightIlls(String.join(",", inspectInformation.getEyeSightIlls()));
                    inspectInfo.setInspectType(inspectInformation.getInspectType());
                    AssessResult assessResult = inspectInformation.getAssessResult();
                    if (Objects.nonNull(assessResult)) {
                        inspectInfo.setAgeHeight(assessResult.getAgeHeight());
                        inspectInfo.setAgeWeight(assessResult.getAgeWeight());
                        inspectInfo.setHeightWeight(assessResult.getHeightWeight());
                        inspectInfo.setHbEvaluate(assessResult.getHb());
                        if (Objects.nonNull(assessResult.getEyesight()))
                            inspectInfo.setEyesight(String.join(",", assessResult.getEyesight()));
                        if (Objects.nonNull(assessResult.getRefraction()))
                            inspectInfo.setRefraction(String.join(",", assessResult.getRefraction()));
                    }
                    return inspectInfo;
                })
                .toList();
    }
}
