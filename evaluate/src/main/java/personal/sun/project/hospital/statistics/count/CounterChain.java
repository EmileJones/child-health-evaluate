package personal.sun.project.hospital.statistics.count;

import org.apache.commons.math3.util.Pair;
import personal.sun.project.hospital.entity.ChildInformation;

import java.util.Collection;
import java.util.HashMap;
import java.util.Collection;
import java.util.Map;
import java.util.stream.Collectors;

public class CounterChain {

    private Map<String, Counter> counters;

    public CounterChain() {
        counters = new HashMap<>();
    }

    public CounterChain register(String key, Counter counter) {
        counters.put(key, counter);
        return this;
    }

    public Map<String, Long> count(Collection<ChildInformation> data) {
        return counters.entrySet().stream()
                .map(entry -> Pair.create(entry.getKey(), entry.getValue().count(data)))
                .collect(Collectors.toMap(Pair::getFirst, Pair::getSecond));
    }
}
