package personal.sun.project.hospital.assess;

import org.apache.poi.ss.usermodel.*;
import org.joda.time.DateTime;
import org.joda.time.Months;
import personal.sun.project.hospital.assess.util.InspectExcelUtil;
import personal.sun.project.hospital.assess.util.StringExcelUtil;
import personal.sun.project.hospital.entity.ChildInformation;
import personal.sun.project.hospital.entity.InspectInformation;
import personal.sun.project.hosptial.utils.ExcelUtil;
import personal.sun.project.hosptial.utils.IdentityUtil;

import java.util.*;

public class ExcelReader implements InputExcelReader {
    private List<ValidRule> validRules = new ArrayList<>();
    private Workbook workbook;

    public ExcelReader(Workbook workbook) {
        this.workbook = workbook;
    }

    private void requireLegality() {
        validRules.forEach(validRule -> {
            validRule.isValid(workbook);
        });
    }

    public void register(ValidRule rule) {
        Objects.requireNonNull(rule);
        validRules.add(rule);
    }

    public List<ChildInformation> getAllChildrenInfo() {
        requireLegality();
        ArrayList<ChildInformation> childInformationList = new ArrayList<>();

        for (int j = 0; j < workbook.getNumberOfSheets(); j++) {
            Sheet sheet = workbook.getSheetAt(j);
            for (int i = 3; i <= sheet.getPhysicalNumberOfRows(); i += 2) {
                Row upRow = sheet.getRow(i);
                Row downRow = sheet.getRow(i + 1);
                if (!InspectExcelUtil.haveInspectData(upRow, downRow))
                    continue;
                ChildInformation childInformation = new ChildInformation();
                ArrayList<InspectInformation> inspectInformationList = new ArrayList<>();
                InspectInformation inspectInformation = new InspectInformation();
                childInformation.setIdentity(ExcelUtil.getString(upRow.getCell(6)));
                childInformation.setName(ExcelUtil.getString(upRow.getCell(3)));
                String gender = ExcelUtil.getString(upRow.getCell(4));
                if (Objects.nonNull(gender))
                    childInformation.setGender(gender.charAt(0));
                childInformation.setNationality(ExcelUtil.getString(upRow.getCell(5)));
                childInformation.setDomicile(ExcelUtil.getString(upRow.getCell(7)));
                String registration = ExcelUtil.getString(upRow.getCell(12));
                if (Objects.nonNull(registration))
                    childInformation.setRegistration(registration.charAt(0));
                childInformation.setFatherName(ExcelUtil.getString(upRow.getCell(9)));
                childInformation.setMotherName(ExcelUtil.getString(upRow.getCell(10)));
                childInformation.setHomeAddress(ExcelUtil.getString(upRow.getCell(8)));
                childInformation.setPhone(ExcelUtil.getIntegerString(upRow.getCell(11)));
                if (ExcelUtil.nonEmptyCell(sheet.getRow(0).getCell(3))) {
                    inspectInformation.setSchoolName(StringExcelUtil.
                            getSubStringFromStartToEnd(sheet.getRow(0).getCell(3).getStringCellValue(), "年", "幼儿园") + "幼儿园");
                    inspectInformation.setClassName(StringExcelUtil.
                            getSubStringFromStartToEnd(sheet.getRow(0).getCell(3).getStringCellValue(), "园", "班") + "班");
                }
                inspectInformation.setHeight(ExcelUtil.getFloat(upRow.getCell(13)));
                inspectInformation.setWeight(ExcelUtil.getFloat(upRow.getCell(14)));
                inspectInformation.setHb(ExcelUtil.getFloat(upRow.getCell(19)));
                inspectInformation.setSpirit(readStringList(upRow.getCell(18)));
                inspectInformation.setToothNum(ExcelUtil.getInteger(upRow.getCell(15)));
                inspectInformation.setDecayedToothNum(ExcelUtil.getInteger(upRow.getCell(16)));
                inspectInformation.setOralIlls(readStringList(upRow.getCell(17)));
                inspectInformation.setNakedEyeVisionL(ExcelUtil.getFloat(downRow.getCell(25)));
                inspectInformation.setNakedEyeVisionR(ExcelUtil.getFloat(upRow.getCell(25)));
                inspectInformation.setSphL(ExcelUtil.getFloat(downRow.getCell(26)));
                inspectInformation.setSphR(ExcelUtil.getFloat(upRow.getCell(26)));
                inspectInformation.setCylL(ExcelUtil.getFloat(downRow.getCell(27)));
                inspectInformation.setCylR(ExcelUtil.getFloat(upRow.getCell(27)));
                inspectInformation.setAxisL(ExcelUtil.getInteger(downRow.getCell(28)));
                inspectInformation.setAxisR(ExcelUtil.getInteger(upRow.getCell(28)));
                inspectInformation.setInspectTime(ExcelUtil.getDate(upRow.getCell(0)));
                inspectInformation.setOther(readStringList(upRow.getCell(31)));
                inspectInformationList.add(inspectInformation);
                childInformation.setInspectInfos(inspectInformationList);
                calculateAndSetAge(childInformation);
                childInformationList.add(childInformation);
            }
        }

        return childInformationList;
    }

    private void calculateAndSetAge(ChildInformation childInformation) {
        DateTime birthday = new DateTime(IdentityUtil.getBirthday(childInformation.getIdentity()));
        childInformation.getInspectInfos()
                .stream()
                .forEach(inspectInformation -> {
                    DateTime inspectTime = new DateTime(inspectInformation.getInspectTime());
                    int months = Months.monthsBetween(birthday, inspectTime).getMonths();
                    inspectInformation.setAgeMonth(months);
                });
    }

    private List<String> readStringList(Cell cell) {
        if (Objects.isNull(cell))
            return null;
        String s = cell.getStringCellValue();
        s = s.strip();
        if (s.contains("、"))
            return Arrays.stream(s.split("、")).toList();
        if (s.contains(","))
            return Arrays.stream(s.split(",")).toList();
        if (s.contains("，"))
            return Arrays.stream(s.split("，")).toList();
        if (s.contains(" "))
            return Arrays.stream(s.split(" ")).toList();
        return null;
    }
}
