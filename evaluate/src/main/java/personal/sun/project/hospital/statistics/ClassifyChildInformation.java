package personal.sun.project.hospital.statistics;

import personal.sun.project.hospital.entity.ChildInformation;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * @author sunhongfei
 */
public class ClassifyChildInformation {
    private Map<String, ClassificationRule> rules = new HashMap<>();

    public Map<String, List<ChildInformation>> classify(List<ChildInformation> data) {
        HashMap<String, List<ChildInformation>> result = new HashMap<>();
        rules.forEach((key, value) -> {
            result.put(key, data.stream().filter(value::judge).collect(Collectors.toList()));
        });
        return result;
    }

    public void register(String key, ClassificationRule rule) {
        rules.put(Objects.requireNonNull(key), Objects.requireNonNull(rule));
    }
}
