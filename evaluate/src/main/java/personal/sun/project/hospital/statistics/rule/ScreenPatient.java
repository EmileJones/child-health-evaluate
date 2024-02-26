package personal.sun.project.hospital.statistics.rule;

import personal.sun.project.hospital.entity.ChildInformation;
import personal.sun.project.hospital.entity.InspectInformation;
import personal.sun.project.hospital.statistics.ClassificationRule;
import personal.sun.project.hosptial.utils.DateUtil;

import java.util.Date;
import java.util.List;
import java.util.Objects;

public class ScreenPatient implements ClassificationRule {
    @Override
    public boolean judge(ChildInformation datum) {
        InspectInformation inspectInfo = datum.getInspectInfos().get(0);
        if (DateUtil.getYear(inspectInfo.getInspectTime()) != DateUtil.getYear(new Date()))
            return false;

        if (Objects.isNull(inspectInfo.getAssessResult()))
            return false;


        return true;
    }

}
