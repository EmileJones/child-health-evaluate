package personal.sun.project.hospital.assess.standarddata.reader;

import org.apache.poi.ss.usermodel.Sheet;
import personal.sun.project.hospital.assess.standarddata.IStandardFileReader;

import java.util.ArrayList;
import java.util.List;

public class HbAssessStandardFileReader implements IStandardFileReader {
    @Override
    public Object read(Sheet sheet) {
        List<Integer> hbList = new ArrayList<>();
        // 添加评价标准
        hbList.add(30);
        hbList.add(60);
        hbList.add(90);
        hbList.add(110);

        return hbList;
    }
}
