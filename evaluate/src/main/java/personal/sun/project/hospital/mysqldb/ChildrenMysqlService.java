package personal.sun.project.hospital.mysqldb;

import org.apache.commons.math3.util.Pair;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import personal.sun.project.hospital.entity.inspect.ChildInformation;
import personal.sun.project.hospital.mysqldb.entity.ChildInfo;
import personal.sun.project.hospital.mysqldb.entity.InspectInfo;
import personal.sun.project.hospital.mysqldb.utils.EntityUtils;
import personal.sun.project.hospital.service.IChildrenDBService;
import personal.sun.utils.DateUtil;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * @author sunhongfei
 */
@Service
public class ChildrenMysqlService implements IChildrenDBService {
    @Autowired
    private ChildInfoMapper childInfoMapper;

    @Autowired
    private InspectInfoMapper inspectInfoMapper;

    @Override
    public List<ChildInformation> getAllDataOfChildrenByIdentity(List<String> identityList, Long userId) {
        Objects.requireNonNull(identityList, "The identity list must be non null");
        Objects.requireNonNull(userId, "The user id must be non null");
        List<ChildInfo> childInfos = childInfoMapper.selectByChildIdentities(identityList);
        if (childInfos == null)
            return new ArrayList<>();
        List<Long> childIds = childInfos
                .stream()
                .map(ChildInfo::getId)
                .collect(Collectors.toList());
        Map<Long, List<InspectInfo>> inspectInfoMap = inspectInfoMapper.selectByChildrenId(childIds)
                .stream()
                .collect(Collectors.groupingBy(InspectInfo::getChildId, Collectors.toList()));
        return childInfos
                .stream()
                .map(childInfo -> EntityUtils.assembleChildInfoAndInspectInfoToChildInformation(childInfo, inspectInfoMap.get(childInfo.getId())))
                .collect(Collectors.toList());
    }

    @Override
    public List<ChildInformation> getAllDataOfChildrenByName(String name, Long userId) {
        Objects.requireNonNull(name, "The name must be non null");
        Objects.requireNonNull(userId, "The user id must be non null");
        ChildInfo condition = new ChildInfo();
        condition.setName(name);
        return childInfoMapper.select(condition).stream()
                .map(childInfo -> {
                    InspectInfo inspectInfo = new InspectInfo();
                    inspectInfo.setChildId(childInfo.getId());
                    inspectInfo.setUserId(userId);
                    List<InspectInfo> inspectInfos = inspectInfoMapper.select(inspectInfo);
                    return EntityUtils.assembleChildInfoAndInspectInfoToChildInformation(childInfo, inspectInfos);
                })
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
    }

    @Override
    public List<ChildInformation> getAllDataOfChildrenByYear(int year, Long userId) {
        Objects.requireNonNull(userId, "The user id must be non null");
        Map<Long, List<InspectInfo>> inspectInfoMap = inspectInfoMapper.selectInspectInfoByYear(year, userId)
                .stream()
                .collect(Collectors.groupingBy(InspectInfo::getChildId, Collectors.toList()));
        if (inspectInfoMap.isEmpty())
            return new ArrayList<>();
        List<ChildInfo> childInfos = childInfoMapper.selectByChildIds(inspectInfoMap.keySet().stream().toList());
        return childInfos.stream()
                .map(childInfo -> EntityUtils.assembleChildInfoAndInspectInfoToChildInformation(childInfo, inspectInfoMap.get(childInfo.getId())))
                .collect(Collectors.toList());
    }

    @Override
    public void updateChild(ChildInformation childInfo) {
        Objects.requireNonNull(childInfo, "The child info must be non null");
        Pair<ChildInfo, List<InspectInfo>> pair = EntityUtils.separateChildInformationToChildInfoAndInspectInfo(childInfo);
        childInfoMapper.update(pair.getFirst());
        pair.getSecond().forEach(inspectInfoMapper::update);
    }

    @Override
    public void insertChildren(List<ChildInformation> childrenList, Long userId) {
        Objects.requireNonNull(childrenList, "The children list must be non null");
        Objects.requireNonNull(userId, "The user id must be non null");
        List<Pair<ChildInfo, List<InspectInfo>>> pairs = childrenList
                .stream()
                .map(EntityUtils::separateChildInformationToChildInfoAndInspectInfo)
                .toList();
        List<ChildInfo> childInfos = pairs
                .stream()
                .map(Pair::getFirst)
                .toList();


        Map<String, Long> identityToId = saveChildInfosAndReturnIdentityToIdMap(childInfos, userId);

        List<InspectInfo> inspectInfos = pairs
                .stream()
                .flatMap(pair -> pair.getSecond().stream())
                .peek(inspectInfo -> {
                    inspectInfo.setUserId(userId);
                    inspectInfo.setChildId(identityToId.get(inspectInfo.getChildIdentity()));
                })
                .toList();
        saveInspectInfos(inspectInfos, userId);

    }

    private Map<String, ChildInfo> getChildInfoWhichIsExistInDB(List<ChildInfo> data, Long userId) {
        List<String> identities = data.stream()
                .map(ChildInfo::getIdentity)
                .toList();
        return childInfoMapper.selectByChildIdentities(identities)
                .stream()
                .collect(Collectors.toMap(ChildInfo::getIdentity, childInfo -> childInfo));
    }

    private Map<String, Long> saveChildInfosAndReturnIdentityToIdMap(List<ChildInfo> childInfos, Long userId) {
        Map<String, ChildInfo> childInfoMapWhichIsExistInDB;
        List<ChildInfo> childInfoWhichNotExistInDB;
        synchronized (childInfoMapper) {
            List<String> identities = childInfos.stream()
                    .map(ChildInfo::getIdentity)
                    .toList();

            childInfoMapWhichIsExistInDB = childInfoMapper.selectByChildIdentities(identities)
                    .stream()
                    .collect(Collectors.toMap(ChildInfo::getIdentity, childInfo -> childInfo));

            childInfoWhichNotExistInDB = childInfos
                    .stream()
                    .filter(childInfo -> !childInfoMapWhichIsExistInDB.containsKey(childInfo.getIdentity()))
                    .toList();

            if (!childInfoWhichNotExistInDB.isEmpty()) {
                childInfoMapper.insert(childInfoWhichNotExistInDB);
            }

            childInfos.stream()
                    .filter(childInfo -> childInfoMapWhichIsExistInDB.containsKey(childInfo.getIdentity()))
                    .map(info -> EntityUtils.extractDiffChildInfoAttributeExceptId(childInfoMapWhichIsExistInDB.get(info.getIdentity()), info))
                    .filter(childInfo -> !EntityUtils.isEmptyExceptId(childInfo))
                    .forEach(childInfoMapper::update);
        }
        return Stream.concat(childInfoWhichNotExistInDB.stream(), childInfoMapWhichIsExistInDB.values().stream())
                .collect(Collectors.toMap(ChildInfo::getIdentity, ChildInfo::getId));
    }

    private void saveInspectInfos(List<InspectInfo> inspectInfoList, final Long userId) {
        synchronized (inspectInfoMapper) {
            List<InspectInfo> conditions = inspectInfoList.stream()
                    .map(inspectInfo -> {
                        InspectInfo condition = new InspectInfo();
                        condition.setInspectTime(inspectInfo.getInspectTime());
                        condition.setChildIdentity(inspectInfo.getChildIdentity());
                        condition.setUserId(userId);
                        return condition;
                    })
                    .toList();

            Map<Pair<String, Date>, InspectInfo> existedData = inspectInfoMapper.selectByChildIdentityAndInspectTime(conditions)
                    .stream()
                    .collect(Collectors.toMap(
                                    info -> Pair.create(info.getChildIdentity(), info.getInspectTime())
                                    , info -> info
                            )
                    );

            existedData.forEach((key, value) -> {
                if (value.getId() == null)
                    System.out.println(value);
            });

            List<InspectInfo> dataThatNotInDB = inspectInfoList.stream()
                    .filter(info -> !existedData.containsKey(Pair.create(info.getChildIdentity(), info.getInspectTime())) &&
                            !existedData.containsKey(Pair.create(info.getChildIdentity(), DateUtil.parse(DateUtil.getYear(info.getInspectTime()) + "/01/01"))))
                    .toList();
            if (!dataThatNotInDB.isEmpty())
                inspectInfoMapper.insert(dataThatNotInDB);

            inspectInfoList.stream()
                    .filter(info -> existedData.containsKey(Pair.create(info.getChildIdentity(), info.getInspectTime())) ||
                            existedData.containsKey(Pair.create(info.getChildIdentity(), DateUtil.parse(DateUtil.getYear(info.getInspectTime()) + "/01/01"))))
                    .map(datum -> {
                        InspectInfo oldDatum = existedData.get(Pair.create(datum.getChildIdentity(), datum.getInspectTime()));
                        if (Objects.isNull(oldDatum))
                            oldDatum = existedData.get(Pair.create(datum.getChildIdentity(), DateUtil.parse(DateUtil.getYear(datum.getInspectTime()) + "/01/01")));
                        return EntityUtils.extractNotExistedInspectInfoAttributeInDB(oldDatum, datum);
                    })
                    .filter(datum -> !EntityUtils.isEmptyExceptId(datum))
                    .forEach(inspectInfoMapper::update);
        }
    }
}
