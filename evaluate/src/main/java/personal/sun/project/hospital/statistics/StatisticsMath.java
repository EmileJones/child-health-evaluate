package personal.sun.project.hospital.statistics;

import org.springframework.stereotype.Component;
import personal.sun.project.hospital.entity.inspect.ChildInformation;
import personal.sun.project.hospital.entity.statistics.*;
import personal.sun.project.hospital.statistics.count.*;
import personal.sun.project.hospital.statistics.count.body.*;
import personal.sun.project.hospital.statistics.count.oral.DecayedToothCounter;
import personal.sun.project.hospital.statistics.count.oral.OtherOralIllsCounter;
import personal.sun.project.hospital.statistics.count.other.OtherIllsCounter;
import personal.sun.project.hospital.statistics.count.vision.*;

import java.util.Collection;
import java.util.Map;
import java.util.Objects;

/**
 * @author sunhongfei
 */
@Component
public class StatisticsMath {
    private static CounterChain bodyStatusCounterChain;
    private static CounterChain oralIllsCounterChain;
    private static CounterChain visionCounterChain;
    private static CounterChain abnormalSpiritCounterChain;
    private static CounterChain otherIllsCounterChain;

    public BodyStatusStatistics gatherBodyStatusStatistics(Collection<ChildInformation> data) {
        Map<String, Long> result = getBodyStatusCounterChain().count(data);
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

    public OralStatusStatistics gatherOralStatusStatistics(Collection<ChildInformation> data) {
        Map<String, Long> result = getOralIllsCounterChain().count(data);
        OralStatusStatistics oralStatusStatistics = new OralStatusStatistics();
        oralStatusStatistics.setOtherNum(result.get("口腔其他"));
        oralStatusStatistics.setHaveDecayedToothNum(result.get("龋齿"));
        return oralStatusStatistics;
    }

    public SpiritStatusStatistics gatherAbnormalSpiritStatistics(Collection<ChildInformation> data) {
        Map<String, Long> result = getAbnormalSpiritCounterChain().count(data);
        SpiritStatusStatistics spiritStatusStatistics = new SpiritStatusStatistics();
        spiritStatusStatistics.setAbnormalSpiritNum(result.get("心理发育偏异"));
        return spiritStatusStatistics;
    }

    public OtherIllsStatistics gatherOtherIllsStatistics(Collection<ChildInformation> data) {
        Map<String, Long> result = getOtherIllsCounterChain().count(data);
        OtherIllsStatistics otherIllsStatistics = new OtherIllsStatistics();
        otherIllsStatistics.setHaveOtherIllsNum(result.get("其他"));
        return otherIllsStatistics;
    }

    public VisionStatusStatistics gatherVisionStatusStatistics(Collection<ChildInformation> data) {
        Map<String, Long> result = getVisionCounterChain().count(data);
        VisionStatusStatistics visionStatusStatistics = new VisionStatusStatistics();
        visionStatusStatistics.setOtherVisionIllsNum(result.get("其他"));
        visionStatusStatistics.setAstigmatismNum(result.get("散光"));
        visionStatusStatistics.setHypopsiaNum(result.get("视力低常"));
        visionStatusStatistics.setShouldBeInspectedNum(result.get("应检人数"));
        visionStatusStatistics.setEyesightInspectNum(result.get("视力实检人数"));
        visionStatusStatistics.setRefractionInspectNum(result.get("屈光实检人数"));
        visionStatusStatistics.setGreatGapEyesightNum(result.get("视力参差"));
        visionStatusStatistics.setShortsightednessNum(result.get("近视"));
        visionStatusStatistics.setLongsightednessNum(result.get("远视"));
        visionStatusStatistics.setGreatGapRefractionNum(result.get("屈光参差"));
        visionStatusStatistics.setDeficiencyStoreOfLongsightednessNum(result.get("远视储备不足"));
        return visionStatusStatistics;
    }

    private static CounterChain getVisionCounterChain() {
        if (Objects.nonNull(visionCounterChain))
            return visionCounterChain;
        visionCounterChain = new CounterChain()
                .register("应检人数", new VisionShouldBeInspectedNumCounter())
                .register("视力实检人数", new EyesightInspectNumCounter())
                .register("屈光实检人数", new RefractionInspectNumCounter())
                .register("视力低常", new HypopsiaCounter())
                .register("视力参差", new GreatGapEyesightCounter())
                .register("近视", new ShortsightednessCounter())
                .register("远视", new LongsightednessCounter())
                .register("散光", new AstigmatismCounter())
                .register("屈光参差", new GreatGapRefractionCounter())
                .register("远视储备不足", new DeficiencyStoreOfLongSightCounter())
                .register("其他", new OtherVisionIllsCounter());
        return visionCounterChain;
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
                .register("中重度贫血", new ModerateToSevereAnemiaCounter())
                .register("应检人数", new ShouldBeInspectedCounter())
                .register("实检人数", new InspectCounter());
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

    private static CounterChain getOtherIllsCounterChain(){
        if (Objects.nonNull(otherIllsCounterChain))
            return otherIllsCounterChain;
        otherIllsCounterChain = new CounterChain()
                .register("其他", new OtherIllsCounter());
        return otherIllsCounterChain;
    }
}
