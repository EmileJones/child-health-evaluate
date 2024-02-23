package personal.sun.project.hospital.statistics;

import personal.sun.project.hospital.entity.ChildInformation;

import java.util.List;
import java.util.Map;

/**
 * @author sunhongfei
 */
public class ClassificationRuleChain {
    private List<ClassificationRule> rules;

    public Map<String, List<ChildInformation>> classify(List<ChildInformation> data) {
        return null;
    }

    public void register(String key, ClassificationRule rule) {

    }
}
