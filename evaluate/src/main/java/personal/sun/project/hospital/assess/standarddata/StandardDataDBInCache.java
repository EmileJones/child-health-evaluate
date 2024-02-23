package personal.sun.project.hospital.assess.standarddata;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.springframework.stereotype.Component;
import personal.sun.project.hospital.assess.standarddata.reader.*;
import personal.sun.project.hospital.exception.CanNotBeResolvedException;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * @author sunhongfei
 */
@Component
public class StandardDataDBInCache implements IStandardDataDB {

    private Map<String, Object> data;
    private Workbook workbook;

    public StandardDataDBInCache() {
        try {
            InputStream resourceAsStream = this.getClass().getClassLoader().getResourceAsStream("软件评估表及标准.xlsx");
            workbook = WorkbookFactory.create(resourceAsStream);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        data = new HashMap<>();
    }

    @Override
    public void register(String key, String sheetName, IStandardFileReader fileReader) {
        data.put(key, fileReader.read(workbook.getSheet(sheetName)));
    }

    @Override
    public <T> T get(String key, Class<T> tClass) {
        Object value = data.get(key);
        if (Objects.nonNull(value) && tClass.isInstance(value))
            return tClass.cast(value);
        throw new CanNotBeResolvedException("key值异常");
    }

}
