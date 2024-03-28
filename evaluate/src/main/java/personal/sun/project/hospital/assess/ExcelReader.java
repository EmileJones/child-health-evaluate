package personal.sun.project.hospital.assess;

import org.apache.poi.ss.usermodel.*;
import org.joda.time.DateTime;
import org.joda.time.Months;
import personal.sun.project.hospital.assess.util.InspectExcelUtil;
import personal.sun.project.hospital.assess.util.StringExcelUtil;
import personal.sun.project.hospital.entity.ChildInformation;
import personal.sun.project.hospital.entity.InspectInformation;
import personal.sun.project.hospital.enumeration.InspectType;
import personal.sun.utils.ExcelUtil;
import personal.sun.utils.IdentityUtil;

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

                if (!InspectExcelUtil.haveInspectData(upRow, downRow)) {
                    inspectInformation.setOther(new ArrayList<>());
                    inspectInformation.getOther().add("未参加体检");
                    inspectInformation.setInspectTime(ExcelUtil.getDate(upRow.getCell(0)));
                    setChildInformation(upRow, childInformation);
                    setInspectTypeAndClassAndSchool(sheet, inspectInformation);
                    continue;
                }

                setChildInformation(upRow, childInformation);
                setInspectTypeAndClassAndSchool(sheet, inspectInformation);
                setInspectInformation(upRow, downRow, childInformation);
                childInformationList.add(childInformation);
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
        childInformation.setPhone(ExcelUtil.getIntegerString(upRow.getCell(11)));
    }

    private int getAge(ChildInformation childInformation) {
        DateTime birthday = new DateTime(IdentityUtil.getBirthday(childInformation.getIdentity()));
        InspectInformation inspectInformation = childInformation.getInspectInfos().get(0);
        DateTime inspectTime = new DateTime(inspectInformation.getInspectTime());
        return Months.monthsBetween(birthday, inspectTime).getMonths();
    }

    private List<String> readStringList(Cell cell) {
        String s = ExcelUtil.getString(cell);
        if (Objects.isNull(s))
            return null;
        List<String> strings = StringExcelUtil.spiltString(s);
        return new ArrayList<>(strings);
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
        inspectInformation.setOther(readStringList(upRow.getCell(32)));
        inspectInformation.setEyeSightIlls(readStringList(upRow.getCell(31)));
        inspectInformation.setAgeMonth(getAge(childInformation));
    }
}
