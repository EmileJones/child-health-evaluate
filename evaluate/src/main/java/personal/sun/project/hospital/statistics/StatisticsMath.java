package personal.sun.project.hospital.statistics;

import org.springframework.stereotype.Component;
import personal.sun.project.hospital.entity.*;
import personal.sun.project.hospital.statistics.count.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * @author sunhongfei
 */
@Component
public class StatisticsMath {
    private static CounterChain bodyStatusCounterChain;
    private static CounterChain oralIllsCounterChain;
    private static CounterChain inspectNumCounterChain;
    private static CounterChain abnormalSpiritCounterChain;

    public BodyStatusStatistics gatherBodyStatusStatistics(List<ChildInformation> data) {
        Map<String, Long> result = new HashMap<>();
        result.putAll(getBodyStatusCounterChain().count(data));
        result.putAll(getInspectNumCounterChain().count(data));
        BodyStatusStatistics bodyStatusStatistics = new BodyStatusStatistics();
        bodyStatusStatistics.setShouldBeInspectedNum(result.get("应检人数"));
        bodyStatusStatistics.setActuallyInspectedNum(result.get("实检人数"));
        bodyStatusStatistics.setLowBmiNum(result.get("消瘦"));
        bodyStatusStatistics.setLowWeightNum(result.get("低体重"));
        bodyStatusStatistics.setExtraSuperBmiNum(result.get("肥胖"));
        bodyStatusStatistics.setSuperBmiNum(result.get("超重"));

        bodyStatusStatistics.setGrowthRetardationNum(result.get("生长迟缓"));
        bodyStatusStatistics.setMildAnemiaNum(result.get("轻度贫血"));
        bodyStatusStatistics.setModerateToSevereAnemiaNum(result.get("中重度贫血"));
        return bodyStatusStatistics;
    }

    public OralStatusStatistics gatherOralStatusStatistics(List<ChildInformation> data) {
        Map<String, Long> result = getOralIllsCounterChain().count(data);
        OralStatusStatistics oralStatusStatistics = new OralStatusStatistics();
        oralStatusStatistics.setOtherNum(result.get("口腔其他"));
        oralStatusStatistics.setHaveDecayedToothNum(result.get("龋齿"));
        return null;
    }


    public EyesightStatusStatistics gatherEyesightStatusStatistics(List<ChildInformation> data) {
        return null;
    }

    public SpiritStatusStatistics gatherAbnormalSpiritStatistics(List<ChildInformation> data) {
        Map<String, Long> result = getAbnormalSpiritCounterChain().count(data);
        SpiritStatusStatistics spiritStatusStatistics = new SpiritStatusStatistics();
        spiritStatusStatistics.setAbnormalSpiritNum(result.get("心理发育偏异"));
        return spiritStatusStatistics;
    }

    private static CounterChain getBodyStatusCounterChain() {
        if (Objects.nonNull(bodyStatusCounterChain))
            return bodyStatusCounterChain;
        bodyStatusCounterChain = new CounterChain()
                .register("低体重", new LowWeightCounter())
                .register("生长迟缓", new GrowthRetardationCounter())
                .register("消瘦", new LowBmiCounter())
                .register("超重", new SuperBmiCounter())
                .register("肥胖", new VerySuperBmiCounter())
                .register("轻度贫血", new MildAnemiaCounter())
                .register("中重度贫血", new ModerateToSevereAnemiaCounter());
        return bodyStatusCounterChain;
    }

    private static CounterChain getOralIllsCounterChain() {
        if (Objects.nonNull(oralIllsCounterChain))
            return oralIllsCounterChain;
        oralIllsCounterChain = new CounterChain()
                .register("龋齿", new DecayedToothCounter())
                .register("口腔其他", new OtherOralIllsCounter());
        return oralIllsCounterChain;
    }

    private static CounterChain getAbnormalSpiritCounterChain() {
        if (Objects.nonNull(abnormalSpiritCounterChain))
            return abnormalSpiritCounterChain;
        abnormalSpiritCounterChain = new CounterChain()
                .register("心理发育偏异", new SpiritCounter());
        return abnormalSpiritCounterChain;
    }

    private static CounterChain getInspectNumCounterChain() {
        if (Objects.nonNull(inspectNumCounterChain))
            return inspectNumCounterChain;
        inspectNumCounterChain = new CounterChain()
                .register("应检人数", new ShouldBeInspectedCounter())
                .register("实检人数", new InspectCounter());
        return inspectNumCounterChain;
    }
}
