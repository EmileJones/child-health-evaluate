package personal.sun.project.hospital.mysqldb.db;

import org.springframework.stereotype.Component;
import personal.sun.project.hospital.entity.ChildInformation;
import personal.sun.project.hospital.entity.InspectInformation;
import personal.sun.project.hospital.enumeration.InspectType;
import personal.sun.project.hospital.mysqldb.entity.ChildInfo;
import personal.sun.project.hospital.mysqldb.entity.InspectInfo;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Random;

@Component
public class TestDB {
    private List<ChildInfo> childInfos;
    private List<InspectInfo> inspectInfos;
    private List<ChildInformation> childInformations;
    private Random random = new Random(20021027);

    public TestDB() {
        initChildInfos();
        initInspectInfos();
        initChildInformation();
    }

    public List<ChildInfo> getChildInfos() {
        return childInfos;
    }

    public List<InspectInfo> getInspectInfos() {
        return inspectInfos;
    }

    public List<ChildInformation> getChildInformations() {
        return childInformations;
    }

    public ChildInfo randomChildInfo() {
        ChildInfo childInfo = new ChildInfo();
        StringBuilder stringBuilder = new StringBuilder("140423");
        for (int j = 0; j < 12; j++) {
            stringBuilder.append(random.nextInt(10));
        }
        childInfo.setIdentity(stringBuilder.toString());
        childInfo.setName(generateRandomChinese(3));
        childInfo.setGender(random.nextBoolean() ? '男' : '女');
        return childInfo;
    }

    private String generateRandomChinese(int length) {
        StringBuilder sb = new StringBuilder(length);
        Random random = new Random();
        for (int i = 0; i < length; i++) {
            // 生成一个随机的汉字
            char chineseChar = (char) (0x4e00 + random.nextInt(0x9fa5 - 0x4e00 + 1));
            sb.append(chineseChar);
        }
        return sb.toString();
    }

    private void initChildInfos() {
        childInfos = new ArrayList<>();
        ChildInfo childInfo = new ChildInfo();
        childInfo.setName("孙鸿飞");
        childInfo.setIdentity("140423200210270054");
        childInfo.setGender('男');
        childInfos.add(childInfo);

        childInfo = new ChildInfo();
        childInfo.setName("疯羊");
        childInfo.setIdentity("140423202410250096");
        childInfo.setGender('女');
        childInfos.add(childInfo);
    }

    private void initInspectInfos() {
        inspectInfos = new ArrayList<>();

        InspectInfo inspectInfo = new InspectInfo();
<<<<<<< HEAD
        inspectInfo.setUserId(1);
=======
        inspectInfo.setUserId(1L);
>>>>>>> develop
        inspectInfo.setChildId(1L);
        inspectInfo.setChildIdentity("140423200210270054");
        inspectInfo.setSchoolName("太原理工");
        inspectInfo.setClassName("软件2018");
        inspectInfo.setInspectTime(new Date(2018, 10, 27));
        inspectInfo.setInspectType(InspectType.IN_RANGE);
        inspectInfos.add(inspectInfo);

        inspectInfo = new InspectInfo();
<<<<<<< HEAD
        inspectInfo.setUserId(1);
=======
        inspectInfo.setUserId(1L);
>>>>>>> develop
        inspectInfo.setChildId(1L);
        inspectInfo.setChildIdentity("140423200210270054");
        inspectInfo.setSchoolName("太原理工");
        inspectInfo.setClassName("软件2018");
        inspectInfo.setInspectTime(new Date(2020, 10, 27));
        inspectInfo.setInspectType(InspectType.IN_RANGE);
        inspectInfos.add(inspectInfo);

        inspectInfo = new InspectInfo();
<<<<<<< HEAD
        inspectInfo.setUserId(1);
=======
        inspectInfo.setUserId(1L);
>>>>>>> develop
        inspectInfo.setChildId(2L);
        inspectInfo.setChildIdentity("140423202410250096");
        inspectInfo.setSchoolName("太原理工");
        inspectInfo.setClassName("软件2222");
        inspectInfo.setInspectTime(new Date(2002, 10, 27));
        inspectInfo.setInspectType(InspectType.IN_RANGE);
        inspectInfos.add(inspectInfo);
    }

    private void initChildInformation() {
        childInformations = new ArrayList<>();
        ChildInformation childInformation = new ChildInformation();
        childInformation.setIdentity("111111111111111111");
        childInformation.setName("wxk");
        ArrayList<InspectInformation> inspectInformations = new ArrayList<>();
        childInformation.setInspectInfos(inspectInformations);
        InspectInformation inspectInformation = new InspectInformation();
        inspectInformation.setInspectTime(new Date(2008, 10, 27));
        inspectInformation.setInspectType(InspectType.PREVIEW_INSPECT);
        inspectInformation.setSchoolName("二小学");
        inspectInformation.setClassName("314");
        inspectInformations.add(inspectInformation);
        childInformations.add(childInformation);
    }

}
