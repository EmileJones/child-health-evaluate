package personal.sun.project.hospital.assess.input;

import personal.sun.project.hospital.assess.rule.ValidRule;
import personal.sun.project.hospital.entity.inspect.ChildInformation;

import java.util.List;

public interface InputExcelReader {
    /**
     * 添加验证文件合法性的规则
     *
     * @param rule 规则
     */
    void register(ValidRule rule);

    /**
     * 获取学生信息
     *
     * @return
     */
    List<ChildInformation> getAllChildrenInfo();
}
