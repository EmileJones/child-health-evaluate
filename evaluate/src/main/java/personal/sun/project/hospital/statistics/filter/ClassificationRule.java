package personal.sun.project.hospital.statistics.filter;

import personal.sun.project.hospital.entity.inspect.ChildInformation;

/**
 * @author sunhongfei
 */
public interface ClassificationRule {
    /**
     * 判断是否属于特定的类型
     * @param datum 数据
     * @return true这属于，false则不属于
     */
    boolean judge(ChildInformation datum);
}
