package personal.sun.project.hospital.assess.input;

import org.apache.poi.ss.usermodel.*;
import org.joda.time.DateTime;
import org.joda.time.Months;
import personal.sun.project.hospital.assess.rule.ValidRule;
import personal.sun.project.hospital.assess.util.InspectExcelUtil;
import personal.sun.project.hospital.assess.util.StringExcelUtil;
import personal.sun.project.hospital.entity.inspect.ChildInformation;
import personal.sun.project.hospital.entity.inspect.InspectInformation;
import personal.sun.project.hospital.enumeration.InspectType;
import personal.sun.utils.DateUtil;
import personal.sun.utils.ExcelUtil;
import personal.sun.utils.IdentityUtil;
import personal.sun.utils.exception.NotAIntegerStr;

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

                if (!InspectExcelUtil.haveChildInformation(upRow))
                    continue;

                ChildInformation childInformation = new ChildInformation();
                InspectInformation inspectInformation = new InspectInformation();
                childInformation.setInspectInfos(new ArrayList<>());
                childInformation.getInspectInfos().add(inspectInformation);
                childInformationList.add(childInformation);

                if (!InspectExcelUtil.haveInspectData(upRow, downRow)) {
                    inspectInformation.setOther(new ArrayList<>());
                    inspectInformation.getOther().add("未参加体检");
                    inspectInformation.setInspectTime(DateTime.parse(getYear(sheet) + "/01/01"));
                    setChildInformation(upRow, childInformation);
                    setInspectTypeAndClassAndSchool(sheet, inspectInformation);
                    continue;
                }

                setChildInformation(upRow, childInformation);
                setInspectTypeAndClassAndSchool(sheet, inspectInformation);
                setInspectInformation(upRow, downRow, childInformation);
            }
        }

        return childInformationList;
    }

    private void setChildInformation(Row upRow, ChildInformation childInformation) {
        childInformation.setIdentity(IdentityUtil.regulate(ExcelUtil.getString(upRow.getCell(6))));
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
        try {
            childInformation.setPhone(ExcelUtil.getIntegerString(upRow.getCell(11)));
        } catch (NotAIntegerStr e) {
            // do nothing
        }
    }

    private int getAge(ChildInformation childInformation) {
        DateTime birthday = new DateTime(IdentityUtil.getBirthday(childInformation.getIdentity()));
        InspectInformation inspectInformation = childInformation.getInspectInfos().get(0);
        DateTime inspectTime = new DateTime(inspectInformation.getInspectTime());
        return Months.monthsBetween(birthday, inspectTime).getMonths();
    }

    private Set<String> readStringToSet(Cell cell) {
        String s = ExcelUtil.getString(cell);
        if (Objects.isNull(s))
            return null;
        return new HashSet<>(StringExcelUtil.spiltString(s));
    }

    private void setInspectTypeAndClassAndSchool(Sheet sheet, InspectInformation inspectInformation) {
        switch (InspectExcelUtil.getInspectType(ExcelUtil.getString(sheet.getRow(0).getCell(3))).orElseThrow()) {
            case IN_RANGE -> {
                inspectInformation.setSchoolName(StringExcelUtil.
                        getSubStringFromStartToEnd(sheet.getRow(0).getCell(3).getStringCellValue(), "年", "幼儿园") + "幼儿园");
                inspectInformation.setClassName(StringExcelUtil.
                        getSubStringFromStartToEnd(sheet.getRow(0).getCell(3).getStringCellValue(), "园", "班") + "班");
                inspectInformation.setInspectType(InspectType.IN_RANGE);
            }
            case NOT_IN_RANGE -> {
                inspectInformation.setSchoolName(StringExcelUtil.
                        getSubStringFromStartToEnd(sheet.getRow(0).getCell(3).getStringCellValue(), "年", "幼儿园") + "幼儿园");
                inspectInformation.setClassName(StringExcelUtil.
                        getSubStringFromStartToEnd(sheet.getRow(0).getCell(3).getStringCellValue(), "园", "班") + "班");
                inspectInformation.setInspectType(InspectType.NOT_IN_RANGE);
            }
            case PREVIEW_INSPECT -> {
                inspectInformation.setSchoolName("入托");
                inspectInformation.setClassName("入托");
                inspectInformation.setInspectType(InspectType.PREVIEW_INSPECT);
            }
        }
    }

    private void setInspectInformation(Row upRow, Row downRow, ChildInformation childInformation) {
        InspectInformation inspectInformation = childInformation.getInspectInfos().get(0);
        inspectInformation.setHeight(ExcelUtil.getFloat(upRow.getCell(13)));
        inspectInformation.setWeight(ExcelUtil.getFloat(upRow.getCell(14)));
        inspectInformation.setHb(ExcelUtil.getFloat(upRow.getCell(19)));
        inspectInformation.setSpirit(readStringToSet(upRow.getCell(18)));
        inspectInformation.setToothNum(ExcelUtil.getInteger(upRow.getCell(15)));
        inspectInformation.setDecayedToothNum(ExcelUtil.getInteger(upRow.getCell(16)));
        inspectInformation.setOralIlls(readStringToSet(upRow.getCell(17)));
        inspectInformation.setNakedEyeVisionL(ExcelUtil.getFloat(downRow.getCell(25)));
        inspectInformation.setNakedEyeVisionR(ExcelUtil.getFloat(upRow.getCell(25)));
        inspectInformation.setSphL(ExcelUtil.getFloat(downRow.getCell(26)));
        inspectInformation.setSphR(ExcelUtil.getFloat(upRow.getCell(26)));
        inspectInformation.setCylL(ExcelUtil.getFloat(downRow.getCell(27)));
        inspectInformation.setCylR(ExcelUtil.getFloat(upRow.getCell(27)));
        inspectInformation.setAxisL(ExcelUtil.getInteger(downRow.getCell(28)));
        inspectInformation.setAxisR(ExcelUtil.getInteger(upRow.getCell(28)));
        inspectInformation.setInspectTime(new DateTime(ExcelUtil.getDate(upRow.getCell(0))));
        inspectInformation.setOther(readStringToSet(upRow.getCell(32)));
        inspectInformation.setEyeSightIlls(readStringToSet(upRow.getCell(31)));
        inspectInformation.setAgeMonth(getAge(childInformation));
    }

    private int getYear(Sheet sheet) {
        Cell titleCell = sheet.getRow(0).getCell(3);
        String title = titleCell.getStringCellValue();
        return Integer.parseInt(title.substring(0, 4));
    }
}
