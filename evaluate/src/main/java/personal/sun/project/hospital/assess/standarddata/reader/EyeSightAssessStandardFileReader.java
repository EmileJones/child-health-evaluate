package personal.sun.project.hospital.assess.standarddata.reader;

import org.apache.poi.ss.usermodel.Sheet;
import personal.sun.project.hospital.assess.standarddata.IStandardFileReader;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EyeSightAssessStandardFileReader implements IStandardFileReader {

    @Override
    public Map<Integer, List<String>> read(Sheet sheet) {
        Map<Integer, List<String>> evaluationCriteria = new HashMap<>();

        List<String> ageEqualSixtyValue = new ArrayList<>();
        ageEqualSixtyValue.add("R≥5.0且L≥5.0");
        ageEqualSixtyValue.add("R≥5.0且L<5.0");
        ageEqualSixtyValue.add("R<5.0且L≥5.0");
        ageEqualSixtyValue.add("R<5.0且L<5.0");
        evaluationCriteria.put(60, ageEqualSixtyValue);

        List<String> ageEqualFortyEightValue = new ArrayList<>();
        ageEqualFortyEightValue.add("R≥4.9且L≥4.9");
        ageEqualFortyEightValue.add("R≥4.9且L<4.9");
        ageEqualFortyEightValue.add("R<4.9且L≥4.9");
        ageEqualFortyEightValue.add("R<4.9且L<4.9");
        evaluationCriteria.put(48, ageEqualFortyEightValue);

        List<String> ageEqualThirtySixValue = new ArrayList<>();
        ageEqualThirtySixValue.add("R≥4.8且L≥4.8");
        ageEqualThirtySixValue.add("R≥4.8且L<4.8");
        ageEqualThirtySixValue.add("R<4.8且L≥4.8");
        ageEqualThirtySixValue.add("R<4.8且L<4.8");
        evaluationCriteria.put(36, ageEqualThirtySixValue);

        return evaluationCriteria;
    }
}
