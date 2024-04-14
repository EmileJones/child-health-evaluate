package personal.sun.project.hospital.statistics;

import org.springframework.stereotype.Component;
import personal.sun.project.hospital.entity.inspect.AssessResult;
import personal.sun.project.hospital.entity.inspect.ChildInformation;
import personal.sun.project.hospital.entity.inspect.InspectInformation;
import personal.sun.project.hospital.entity.patient.Patient;
import personal.sun.project.hospital.entity.patient.RefractionPatient;
import personal.sun.project.hospital.statistics.filter.PatientFilter;
import personal.sun.project.hospital.statistics.filter.RefractionFilter;

import java.util.Collection;
import java.util.stream.Collectors;

@Component
public class PatientsMath {
    public Collection<Patient> getPatients(Collection<ChildInformation> data) {
        return data.stream()
                .filter(new PatientFilter()::judge)
                .map(this::convertChildInfomationToPatient)
                .collect(Collectors.toSet());
    }

    public Collection<RefractionPatient> getRefractionPatients(Collection<ChildInformation> data) {
        return data.stream()
                .filter(new RefractionFilter()::judge)
                .map(this::convertChildInfomationToRefractionPatient)
                .collect(Collectors.toSet());
    }

    private Patient convertChildInfomationToPatient(ChildInformation info) {
        Patient patient = new Patient();
        InspectInformation inspectInformation = info.getInspectInfos().get(0);
        AssessResult assessResult = inspectInformation.getAssessResult();

        patient.setDomicile(info.getDomicile());
        patient.setFatherName(info.getFatherName());
        patient.setMotherName(info.getMotherName());
        patient.setName(info.getName());
        patient.setHomeAddress(info.getHomeAddress());
        patient.setIdentity(info.getIdentity());
        patient.setGender(info.getGender());
        patient.setNationality(info.getNationality());
        patient.setPhone(info.getPhone());
        patient.setRegistration(info.getRegistration());

        patient.setInspectTime(inspectInformation.getInspectTime());
        patient.setAgeMonth(inspectInformation.getAgeMonth());
        patient.setClassName(inspectInformation.getClassName());
        patient.setSchoolName(inspectInformation.getSchoolName());
        patient.setHb(inspectInformation.getHb());
        patient.setDecayedToothNum(inspectInformation.getDecayedToothNum());
        patient.setToothNum(inspectInformation.getToothNum());
        patient.setOther(inspectInformation.getOther());
        patient.setOralIlls(inspectInformation.getOralIlls());
        patient.setWeight(inspectInformation.getWeight());
        patient.setHeight(inspectInformation.getHeight());
        patient.setSpirit(inspectInformation.getSpirit());

        patient.setAgeHeight(assessResult.getAgeHeight());
        patient.setHbEvaluate(assessResult.getHb());
        patient.setAgeWeight(assessResult.getAgeWeight());
        patient.setHeightWeight(assessResult.getHeightWeight());
        return patient;
    }

    private RefractionPatient convertChildInfomationToRefractionPatient(ChildInformation info) {
        RefractionPatient patient = new RefractionPatient();
        InspectInformation inspectInformation = info.getInspectInfos().get(0);
        AssessResult assessResult = inspectInformation.getAssessResult();

        patient.setDomicile(info.getDomicile());
        patient.setFatherName(info.getFatherName());
        patient.setMotherName(info.getMotherName());
        patient.setName(info.getName());
        patient.setHomeAddress(info.getHomeAddress());
        patient.setIdentity(info.getIdentity());
        patient.setGender(info.getGender());

        patient.setNationality(info.getNationality());
        patient.setPhone(info.getPhone());
        patient.setRegistration(info.getRegistration());

        patient.setInspectTime(inspectInformation.getInspectTime());
        patient.setAgeMonth(inspectInformation.getAgeMonth());
        patient.setClassName(inspectInformation.getClassName());
        patient.setSchoolName(inspectInformation.getSchoolName());
        patient.setOther(inspectInformation.getEyeSightIlls());
        patient.setAxisL(inspectInformation.getAxisL());
        patient.setAxisR(inspectInformation.getAxisR());
        patient.setNakedEyeVisionL(inspectInformation.getNakedEyeVisionL());
        patient.setNakedEyeVisionR(inspectInformation.getNakedEyeVisionR());
        patient.setCylL(inspectInformation.getCylL());
        patient.setCylR(inspectInformation.getCylR());
        patient.setSphL(inspectInformation.getSphL());
        patient.setSphR(inspectInformation.getSphR());

        patient.setRefraction(assessResult.getRefraction());
        patient.setEyesight(assessResult.getEyesight());


        return patient;
    }
}
