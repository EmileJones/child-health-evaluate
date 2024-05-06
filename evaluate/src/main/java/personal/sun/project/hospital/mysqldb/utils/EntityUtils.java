package personal.sun.project.hospital.mysqldb.utils;

import org.joda.time.DateTime;
import personal.sun.project.hospital.entity.inspect.AssessResult;
import personal.sun.project.hospital.entity.inspect.ChildInformation;
import personal.sun.project.hospital.entity.inspect.InspectInformation;
import personal.sun.project.hospital.entity.inspect.UploadStatus;
import personal.sun.project.hospital.entity.table.ChildInformationTable;
import personal.sun.project.hospital.entity.table.InspectInformationTable;
import personal.sun.project.hospital.entity.table.UploadStatusTable;
import personal.sun.utils.entity.Triple;

import java.util.*;
import java.util.stream.Collectors;

public class EntityUtils {

    public static InspectInformationTable copyAssessResult(InspectInformationTable origin, InspectInformationTable target) {
        target.setHbEvaluate(origin.getHbEvaluate());
        target.setAgeWeight(origin.getAgeWeight());
        target.setAgeHeight(origin.getAgeHeight());
        target.setHeightWeight(origin.getHeightWeight());
        target.setRefraction(origin.getRefraction());
        target.setEyesight(origin.getEyesight());
        target.setOther(origin.getOther());
        return target;
    }

    public static ChildInformationTable extractDiffChildInfoAttributeExceptId(ChildInformationTable oldDatum, ChildInformationTable newDatum) {
        ChildInformationTable childInformationTable = new ChildInformationTable();
        childInformationTable.setId(oldDatum.getId());
        if (!Objects.equals(oldDatum.getDomicile(), newDatum.getDomicile()))
            childInformationTable.setDomicile(newDatum.getDomicile());
        if (!Objects.equals(oldDatum.getFatherName(), newDatum.getFatherName()))
            childInformationTable.setFatherName(newDatum.getFatherName());
        if (!Objects.equals(oldDatum.getMotherName(), newDatum.getMotherName()))
            childInformationTable.setMotherName(newDatum.getMotherName());
        if (!Objects.equals(oldDatum.getPhone(), newDatum.getPhone()))
            childInformationTable.setPhone(newDatum.getPhone());
        if (!Objects.equals(oldDatum.getHomeAddress(), newDatum.getHomeAddress()))
            childInformationTable.setHomeAddress(newDatum.getHomeAddress());
        if (!Objects.equals(oldDatum.getNationality(), newDatum.getNationality()))
            childInformationTable.setNationality(newDatum.getNationality());
        if (!Objects.equals(oldDatum.getRegistration(), newDatum.getRegistration()))
            childInformationTable.setRegistration(newDatum.getRegistration());
        return childInformationTable;
    }

    public static InspectInformationTable extractNotExistedInspectInfoAttributeInDB(InspectInformationTable oldDatum, InspectInformationTable newDatum) {
        if (Objects.nonNull(oldDatum.getOther()) && oldDatum.getOther().contains("未参加体检")) {
            InspectInformationTable clone = newDatum.clone();
            clone.setId(oldDatum.getId());
            clone.setChildIdentity(null);
            clone.setClassName(null);
            clone.setSchoolName(null);
            clone.setInspectType(null);
            return clone;
        }

        InspectInformationTable inspectInformationTable = new InspectInformationTable();
        inspectInformationTable.setId(oldDatum.getId());
        if (Objects.isNull(oldDatum.getChildIdentity()))
            inspectInformationTable.setChildIdentity(newDatum.getChildIdentity());
        if (Objects.isNull(oldDatum.getInspectTime()))
            inspectInformationTable.setInspectTime(newDatum.getInspectTime());
        if (Objects.isNull(oldDatum.getClassName()))
            inspectInformationTable.setClassName(newDatum.getClassName());
        if (Objects.isNull(oldDatum.getSchoolName()))
            inspectInformationTable.setSchoolName(newDatum.getSchoolName());
        if (Objects.isNull(oldDatum.getAge()))
            inspectInformationTable.setAge(newDatum.getAge());
        if (Objects.isNull(oldDatum.getHb()))
            inspectInformationTable.setHb(newDatum.getHb());
        if (Objects.isNull(oldDatum.getHeight()))
            inspectInformationTable.setHeight(newDatum.getHeight());
        if (Objects.isNull(oldDatum.getWeight()))
            inspectInformationTable.setWeight(newDatum.getWeight());
        if (Objects.isNull(oldDatum.getAxisL()))
            inspectInformationTable.setAxisL(newDatum.getAxisL());
        if (Objects.isNull(oldDatum.getAxisR()))
            inspectInformationTable.setAxisR(newDatum.getAxisR());
        if (Objects.isNull(oldDatum.getCylL()))
            inspectInformationTable.setCylL(newDatum.getCylL());
        if (Objects.isNull(oldDatum.getCylR()))
            inspectInformationTable.setCylR(newDatum.getCylR());
        if (Objects.isNull(oldDatum.getSphL()))
            inspectInformationTable.setSphL(newDatum.getSphL());
        if (Objects.isNull(oldDatum.getSphR()))
            inspectInformationTable.setSphR(newDatum.getSphR());
        if (Objects.isNull(oldDatum.getNakedEyeVisionL()))
            inspectInformationTable.setNakedEyeVisionL(newDatum.getNakedEyeVisionL());
        if (Objects.isNull(oldDatum.getNakedEyeVisionR()))
            inspectInformationTable.setNakedEyeVisionR(newDatum.getNakedEyeVisionR());
        if (Objects.isNull(oldDatum.getToothNum()))
            inspectInformationTable.setToothNum(newDatum.getToothNum());
        if (Objects.isNull(oldDatum.getDecayedToothNum()))
            inspectInformationTable.setDecayedToothNum(newDatum.getDecayedToothNum());
        if (Objects.isNull(oldDatum.getOralIlls()))
            inspectInformationTable.setOralIlls(newDatum.getOralIlls());
        if (Objects.isNull(oldDatum.getSpirit()))
            inspectInformationTable.setSpirit(newDatum.getSpirit());
        if (Objects.isNull(oldDatum.getAgeHeight()))
            inspectInformationTable.setAgeHeight(newDatum.getAgeHeight());
        if (Objects.isNull(oldDatum.getAgeWeight()))
            inspectInformationTable.setAgeWeight(newDatum.getAgeWeight());
        if (Objects.isNull(oldDatum.getHeightWeight()))
            inspectInformationTable.setHeightWeight(newDatum.getHeightWeight());
        if (Objects.isNull(oldDatum.getHbEvaluate()))
            inspectInformationTable.setHbEvaluate(newDatum.getHbEvaluate());
        if (Objects.isNull(oldDatum.getEyesight()))
            inspectInformationTable.setEyesight(newDatum.getEyesight());
        if (Objects.isNull(oldDatum.getRefraction()))
            inspectInformationTable.setRefraction(newDatum.getRefraction());
        if (Objects.isNull(oldDatum.getOther()))
            inspectInformationTable.setOther(newDatum.getOther());
        if (Objects.isNull(oldDatum.getEyeSightIlls()))
            inspectInformationTable.setEyeSightIlls(oldDatum.getEyeSightIlls());
        return inspectInformationTable;
    }


    public static Triple<ChildInformationTable, List<InspectInformationTable>, List<UploadStatusTable>> separate(ChildInformation information) {
        ChildInformationTable childInformationTable = extractChildInfoFromChildInformation(information);
        List<InspectInformationTable> inspectInformationTables = extractInspectInfoFromChildInformation(information);
        List<UploadStatusTable> uploadStatusTableList = extractUploadStatusTableFromChildInformation(information);
        return new Triple<>(childInformationTable, inspectInformationTables, uploadStatusTableList);
    }

    private static List<UploadStatusTable> extractUploadStatusTableFromChildInformation(ChildInformation information) {
        return information.getInspectInfos().stream().map(i -> {
            UploadStatus uploadStatus = i.getUploadStatus();
            UploadStatusTable uploadStatusTable = new UploadStatusTable();
            uploadStatusTable.setChildIdentity(information.getIdentity());
            uploadStatusTable.setStatus(uploadStatus.getStatus());
            uploadStatusTable.setMessage(uploadStatus.getMessage());
            uploadStatusTable.setNeedUpload(uploadStatus.isNeedUpload());
            return uploadStatusTable;
        }).toList();
    }

    public static ChildInformation assemble(ChildInformationTable childInformationTable, List<InspectInformationTable> inspectInformationTables, List<UploadStatusTable> uploadStatusTableList) {
        ChildInformation assemble = assemble(childInformationTable, inspectInformationTables);
        if (uploadStatusTableList == null || uploadStatusTableList.isEmpty())
            return assemble;
        Map<Long, UploadStatusTable> collect = uploadStatusTableList.stream().collect(Collectors.toMap(UploadStatusTable::getInspectId, s -> s));
        assemble.getInspectInfos().forEach(inspectInformation -> {
            UploadStatusTable uploadStatusTable = collect.get(inspectInformation.getId());
            UploadStatus attr = new UploadStatus();
            attr.setMessage(uploadStatusTable.getMessage());
            attr.setStatus(uploadStatusTable.getStatus());
            attr.setNeedUpload(uploadStatusTable.getNeedUpload());
            inspectInformation.setUploadStatus(attr);
        });
        return assemble;
    }

    public static ChildInformation assemble(ChildInformationTable childInformationTable, List<InspectInformationTable> inspectInformationTables) {
        if (childInformationTable == null || inspectInformationTables == null || inspectInformationTables.isEmpty())
            return null;
        ChildInformation childInformation = new ChildInformation();
        childInformation.setId(childInformationTable.getId());
        childInformation.setIdentity(childInformationTable.getIdentity());
        childInformation.setName(childInformationTable.getName());
        childInformation.setNationality(childInformationTable.getNationality());
        childInformation.setPhone(childInformationTable.getPhone());
        childInformation.setHomeAddress(childInformationTable.getHomeAddress());
        childInformation.setFatherName(childInformationTable.getFatherName());
        childInformation.setMotherName(childInformationTable.getMotherName());
        childInformation.setGender(childInformationTable.getGender());
        childInformation.setRegistration(childInformationTable.getRegistration());
        childInformation.setDomicile(childInformationTable.getDomicile());
        List<InspectInformation> inspectInformationList = inspectInformationTables
                .stream()
                .map(inspectInformationTable -> {
                    InspectInformation inspectInformation = new InspectInformation();
                    inspectInformation.setId(inspectInformationTable.getId());
                    inspectInformation.setInspectTime(new DateTime(inspectInformationTable.getInspectTime()));
                    inspectInformation.setClassName(inspectInformationTable.getClassName());
                    inspectInformation.setSchoolName(inspectInformationTable.getSchoolName());
                    inspectInformation.setAgeMonth(inspectInformationTable.getAge());
                    inspectInformation.setHb(inspectInformationTable.getHb());
                    inspectInformation.setHeight(inspectInformationTable.getHeight());
                    inspectInformation.setWeight(inspectInformationTable.getWeight());
                    inspectInformation.setAxisL(inspectInformationTable.getAxisL());
                    inspectInformation.setAxisR(inspectInformationTable.getAxisR());
                    inspectInformation.setCylL(inspectInformationTable.getCylL());
                    inspectInformation.setCylR(inspectInformationTable.getCylR());
                    inspectInformation.setSphL(inspectInformationTable.getSphL());
                    inspectInformation.setSphR(inspectInformationTable.getSphR());
                    inspectInformation.setNakedEyeVisionL(inspectInformationTable.getNakedEyeVisionL());
                    inspectInformation.setNakedEyeVisionR(inspectInformationTable.getNakedEyeVisionR());
                    inspectInformation.setToothNum(inspectInformationTable.getToothNum());
                    inspectInformation.setDecayedToothNum(inspectInformationTable.getDecayedToothNum());
                    if (Objects.nonNull(inspectInformationTable.getOralIlls()))
                        inspectInformation.setOralIlls(Arrays.stream(inspectInformationTable.getOralIlls().split(",")).collect(Collectors.toSet()));
                    if (Objects.nonNull(inspectInformationTable.getSpirit()))
                        inspectInformation.setSpirit(Arrays.stream(inspectInformationTable.getSpirit().split(",")).collect(Collectors.toSet()));
                    if (Objects.nonNull(inspectInformationTable.getOther()))
                        inspectInformation.setOther(Arrays.stream(inspectInformationTable.getOther().split(",")).collect(Collectors.toSet()));
                    if (Objects.nonNull(inspectInformationTable.getEyeSightIlls()))
                        inspectInformation.setEyeSightIlls(Arrays.stream(inspectInformationTable.getEyeSightIlls().split(",")).collect(Collectors.toSet()));
                    inspectInformation.setInspectType(inspectInformationTable.getInspectType());
                    AssessResult assessResult = new AssessResult();
                    assessResult.setAgeHeight(inspectInformationTable.getAgeHeight());
                    assessResult.setAgeWeight(inspectInformationTable.getAgeWeight());
                    assessResult.setHeightWeight(inspectInformationTable.getHeightWeight());
                    assessResult.setHb(inspectInformationTable.getHbEvaluate());
                    if (Objects.nonNull(inspectInformationTable.getEyesight()))
                        assessResult.setEyesight(Arrays.stream(inspectInformationTable.getEyesight().split(",")).collect(Collectors.toSet()));
                    if (Objects.nonNull(inspectInformationTable.getRefraction()))
                        assessResult.setRefraction(Arrays.stream(inspectInformationTable.getRefraction().split(",")).collect(Collectors.toSet()));
                    inspectInformation.setAssessResult(assessResult);
                    return inspectInformation;
                }).toList();
        childInformation.setInspectInfos(inspectInformationList);
        return childInformation;
    }

    public static boolean isEmptyExceptId(ChildInformationTable childInformationTable) {
        if (Objects.nonNull(childInformationTable.getDomicile()))
            return false;
        if (Objects.nonNull(childInformationTable.getFatherName()))
            return false;
        if (Objects.nonNull(childInformationTable.getMotherName()))
            return false;
        if (Objects.nonNull(childInformationTable.getPhone()))
            return false;
        if (Objects.nonNull(childInformationTable.getHomeAddress()))
            return false;
        if (Objects.nonNull(childInformationTable.getNationality()))
            return false;
        if (Objects.nonNull(childInformationTable.getRegistration()))
            return false;
        return true;
    }

    public static boolean isEmptyExceptId(InspectInformationTable datum) {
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

    private static ChildInformationTable extractChildInfoFromChildInformation(ChildInformation childInformation) {
        ChildInformationTable childInformationTable = new ChildInformationTable();
        childInformationTable.setId(childInformation.getId());
        childInformationTable.setIdentity(childInformation.getIdentity());
        childInformationTable.setRegistration(childInformation.getRegistration());
        childInformationTable.setName(childInformation.getName());
        childInformationTable.setNationality(childInformation.getNationality());
        childInformationTable.setPhone(childInformation.getPhone());
        childInformationTable.setHomeAddress(childInformation.getHomeAddress());
        childInformationTable.setFatherName(childInformation.getFatherName());
        childInformationTable.setMotherName(childInformation.getMotherName());
        childInformationTable.setGender(childInformation.getGender());
        childInformationTable.setDomicile(childInformation.getDomicile());
        return childInformationTable;
    }

    private static List<InspectInformationTable> extractInspectInfoFromChildInformation(ChildInformation childInformation) {
        if (Objects.isNull(childInformation.getInspectInfos()))
            return new ArrayList<>();
        return childInformation.getInspectInfos()
                .stream()
                .map(inspectInformation -> {
                    InspectInformationTable inspectInformationTable = new InspectInformationTable();
                    inspectInformationTable.setId(inspectInformation.getId());
                    inspectInformationTable.setChildIdentity(childInformation.getIdentity());
                    inspectInformationTable.setChildId(childInformation.getId());
                    inspectInformationTable.setInspectTime(inspectInformation.getInspectTime().toDate());
                    inspectInformationTable.setClassName(inspectInformation.getClassName());
                    inspectInformationTable.setSchoolName(inspectInformation.getSchoolName());
                    inspectInformationTable.setAge(inspectInformation.getAgeMonth());
                    inspectInformationTable.setHb(inspectInformation.getHb());
                    inspectInformationTable.setHeight(inspectInformation.getHeight());
                    inspectInformationTable.setWeight(inspectInformation.getWeight());
                    inspectInformationTable.setAxisL(inspectInformation.getAxisL());
                    inspectInformationTable.setAxisR(inspectInformation.getAxisR());
                    inspectInformationTable.setCylL(inspectInformation.getCylL());
                    inspectInformationTable.setCylR(inspectInformation.getCylR());
                    inspectInformationTable.setSphL(inspectInformation.getSphL());
                    inspectInformationTable.setSphR(inspectInformation.getSphR());
                    inspectInformationTable.setNakedEyeVisionL(inspectInformation.getNakedEyeVisionL());
                    inspectInformationTable.setNakedEyeVisionR(inspectInformation.getNakedEyeVisionR());
                    inspectInformationTable.setToothNum(inspectInformation.getToothNum());
                    inspectInformationTable.setDecayedToothNum(inspectInformation.getDecayedToothNum());
                    if (Objects.nonNull(inspectInformation.getOralIlls()))
                        inspectInformationTable.setOralIlls(String.join(",", inspectInformation.getOralIlls()));
                    if (Objects.nonNull(inspectInformation.getSpirit()))
                        inspectInformationTable.setSpirit(String.join(",", inspectInformation.getSpirit()));
                    if (Objects.nonNull(inspectInformation.getOther()))
                        inspectInformationTable.setOther(String.join(",", inspectInformation.getOther()));
                    if (Objects.nonNull(inspectInformation.getEyeSightIlls()))
                        inspectInformationTable.setEyeSightIlls(String.join(",", inspectInformation.getEyeSightIlls()));
                    inspectInformationTable.setInspectType(inspectInformation.getInspectType());
                    AssessResult assessResult = inspectInformation.getAssessResult();
                    if (Objects.nonNull(assessResult)) {
                        inspectInformationTable.setAgeHeight(assessResult.getAgeHeight());
                        inspectInformationTable.setAgeWeight(assessResult.getAgeWeight());
                        inspectInformationTable.setHeightWeight(assessResult.getHeightWeight());
                        inspectInformationTable.setHbEvaluate(assessResult.getHb());
                        if (Objects.nonNull(assessResult.getEyesight()))
                            inspectInformationTable.setEyesight(String.join(",", assessResult.getEyesight()));
                        if (Objects.nonNull(assessResult.getRefraction()))
                            inspectInformationTable.setRefraction(String.join(",", assessResult.getRefraction()));
                    }
                    return inspectInformationTable;
                })
                .toList();
    }


}
