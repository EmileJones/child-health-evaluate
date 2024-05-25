
package personal.sun.project.hospital.assess.input;
import org.apache.poi.ss.usermodel.Workbook;
import personal.sun.project.hospital.exception.CanBeResolvedException;

/**
 * @author sunhongfei
 */
public interface ValidRule {
    /**
     * 判断文件是否合法，如果不合法，则抛出异常
     *
     * @param workbook 文件
     * @throws CanBeResolvedException
     */
    void isValid(Workbook workbook);
}
