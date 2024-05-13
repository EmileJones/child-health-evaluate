package personal.sun.project.hospital.mysqldb;

import org.joda.time.DateTime;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import personal.sun.project.hospital.entity.inspect.ChildInformation;
import personal.sun.project.hospital.entity.table.ChildInformationTable;
import personal.sun.project.hospital.entity.table.InspectInformationTable;
import personal.sun.project.hospital.entity.table.UploadStatusTable;
import personal.sun.project.hospital.mysqldb.utils.EntityUtils;
import personal.sun.project.hospital.service.IChildrenDBService;
import personal.sun.utils.entity.Pair;
import personal.sun.utils.entity.Triple;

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

    @Autowired
    private UploadStatusMapper uploadStatusMapper;

    @Override
    public List<ChildInformation> getAllDataOfChildrenByIdentity(List<String> identityList, Long userId) {
        Objects.requireNonNull(identityList, "The identity list must be non null");
        Objects.requireNonNull(userId, "The user id must be non null");
        List<ChildInformationTable> childInformationTables = childInfoMapper.selectByChildIdentities(identityList);
        if (childInformationTables == null || childInformationTables.isEmpty())
            return new ArrayList<>();
        List<Long> childIds = childInformationTables
                .stream()
                .map(ChildInformationTable::getId)
                .collect(Collectors.toList());
        Map<Long, List<InspectInformationTable>> inspectInfoMap = inspectInfoMapper.selectByChildrenId(childIds)
                .stream()
                .collect(Collectors.groupingBy(InspectInformationTable::getChildId, Collectors.toList()));
        return childInformationTables
                .stream()
                .map(childInformationTable -> EntityUtils.assemble(childInformationTable, inspectInfoMap.get(childInformationTable.getId())))
                .collect(Collectors.toList());
    }

    @Override
    public List<ChildInformation> getAllDataOfChildrenByName(String name, Long userId) {
        Objects.requireNonNull(name, "The name must be non null");
        Objects.requireNonNull(userId, "The user id must be non null");
        ChildInformationTable condition = new ChildInformationTable();
        condition.setName(name);
        return childInfoMapper.select(condition).stream()
                .map(childInformationTable -> {
                    InspectInformationTable inspectInformationTable = new InspectInformationTable();
                    inspectInformationTable.setChildId(childInformationTable.getId());
                    inspectInformationTable.setUserId(userId);
                    List<InspectInformationTable> inspectInformationTables = inspectInfoMapper.select(inspectInformationTable);
                    return EntityUtils.assemble(childInformationTable, inspectInformationTables);
                })
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
    }

    @Override
    public List<ChildInformation> getAllDataOfChildrenByYear(int year, Long userId) {
        Objects.requireNonNull(userId, "The user id must be non null");
        Map<Long, List<InspectInformationTable>> inspectInfoMap = inspectInfoMapper.selectInspectInfoByYear(year, userId)
                .stream()
                .collect(Collectors.groupingBy(InspectInformationTable::getChildId, Collectors.toList()));
        if (inspectInfoMap.isEmpty())
            return new ArrayList<>();
        List<ChildInformationTable> childInformationTables = childInfoMapper.selectByChildIds(inspectInfoMap.keySet().stream().toList());
        return childInformationTables.stream()
                .map(childInformationTable -> EntityUtils.assemble(childInformationTable, inspectInfoMap.get(childInformationTable.getId())))
                .collect(Collectors.toList());
    }

    @Override
    public List<ChildInformation> getNeedUploadChildrenInformation(int limit, Long userId) {
        UploadStatusTable condition = new UploadStatusTable();
        condition.setNeedUpload(true);
        condition.setStatus(0);
        List<UploadStatusTable> select = uploadStatusMapper.select(condition);
        if (select.isEmpty())
            return new ArrayList<>();
        if (select.size() > limit)
            select = select.subList(0, limit);
        List<InspectInformationTable> inspectInformationTables = inspectInfoMapper.selectById(select.stream().map(UploadStatusTable::getInspectId).toList());
        Map<Long, InspectInformationTable> idToInspectInfoTable = inspectInformationTables
                .stream()
                .collect(Collectors.toMap(InspectInformationTable::getId, i -> i));
        Map<String, ChildInformationTable> identityToChildInfoTable = childInfoMapper.selectByChildIdentities(inspectInformationTables
                        .stream().map(InspectInformationTable::getChildIdentity).toList())
                .stream()
                .collect(Collectors.toMap(ChildInformationTable::getIdentity, c -> c));
        return select.stream().map(ust -> {
            InspectInformationTable inspectInformationTable = idToInspectInfoTable.get(ust.getInspectId());
            ChildInformationTable childInformationTable = identityToChildInfoTable.get(inspectInformationTable.getChildIdentity());
            return EntityUtils.assemble(childInformationTable, List.of(inspectInformationTable), List.of(ust));
        }).toList();
    }

    @Override
    public void updateChild(ChildInformation childInfo) {
        Objects.requireNonNull(childInfo, "The child info must be non null");
        Triple<ChildInformationTable, List<InspectInformationTable>, List<UploadStatusTable>> triples = EntityUtils.separate(childInfo);
        childInfoMapper.update(triples.getFirst());
        // todo 需要给uploadStatusTable添加上inspectId
        triples.getSecond().forEach(inspectInfoMapper::update);
        triples.getThird().forEach(uploadStatusMapper::update);
    }

    @Override
    public void updateUploadStatus(List<UploadStatusTable> uploadStatusTableList, Long userId) {
        uploadStatusTableList.forEach(uploadStatusMapper::update);
    }

    @Override
    public List<UploadStatusTable> selectUploadStatusByInspectId(List<Long> inspectIds, Long userId) {
        if(inspectIds == null || inspectIds.isEmpty())
            return new ArrayList<>();
        return uploadStatusMapper.selectByInspectId(inspectIds);
    }

    @Override
    public void insertChildren(List<ChildInformation> childrenList, Long userId) {
        Objects.requireNonNull(childrenList, "The children list must be non null");
        Objects.requireNonNull(userId, "The user id must be non null");
        List<Triple<ChildInformationTable, List<InspectInformationTable>, List<UploadStatusTable>>> triples = childrenList
                .stream()
                .map(EntityUtils::separate)
                .toList();
        List<ChildInformationTable> childInformationTables = triples
                .stream()
                .map(Triple::getFirst)
                .toList();


        Map<String, Long> identityToId = saveChildInfosAndReturnIdentityToIdMap(childInformationTables, userId);

        List<InspectInformationTable> inspectInformationTables = triples
                .stream()
                .flatMap(pair -> pair.getSecond().stream())
                .peek(inspectInformationTable -> {
                    inspectInformationTable.setUserId(userId);
                    inspectInformationTable.setChildId(identityToId.get(inspectInformationTable.getChildIdentity()));
                })
                .toList();
        Map<String, Long> stringLongMap = saveInspectInfos(inspectInformationTables, userId);
        List<UploadStatusTable> list = triples.stream().map(Triple::getThird).flatMap(Collection::stream).peek(t -> t.setInspectId(stringLongMap.get(t.getChildIdentity()))).toList();
        saveUploadStatusTable(list);
    }

    private void saveUploadStatusTable(List<UploadStatusTable> tables) {
        // 查看数据库数据
        Map<Long, UploadStatusTable> existedDateInDB = uploadStatusMapper.selectByInspectId(tables.stream().map(UploadStatusTable::getInspectId).toList())
                .stream().collect(Collectors.toMap(UploadStatusTable::getInspectId, t -> t));

        List<UploadStatusTable> notInDBData = tables.stream().filter(t -> !existedDateInDB.containsKey(t.getInspectId())).toList();
        // 如果数据库中不存在则保存
        if (!notInDBData.isEmpty())
            uploadStatusMapper.insert(notInDBData);
        // 如果数据库中存在，如果是未参加体检则覆盖原数据
        List<UploadStatusTable> alreadyInDBData = tables.stream()
                .filter(t -> {
                    if (!existedDateInDB.containsKey(t.getInspectId()))
                        return false;
                    UploadStatusTable db = existedDateInDB.get(t.getInspectId());
                    return db.getStatus() == 5;
                })
                .toList();
        if (!alreadyInDBData.isEmpty())
            alreadyInDBData.forEach(uploadStatusMapper::update);
    }

    private Map<String, ChildInformationTable> getChildInfoWhichIsExistInDB(List<ChildInformationTable> data, Long userId) {
        List<String> identities = data.stream()
                .map(ChildInformationTable::getIdentity)
                .toList();
        return childInfoMapper.selectByChildIdentities(identities)
                .stream()
                .collect(Collectors.toMap(ChildInformationTable::getIdentity, childInformationTable -> childInformationTable));
    }

    private Map<String, Long> saveChildInfosAndReturnIdentityToIdMap(List<ChildInformationTable> childInformationTables, Long userId) {
        Map<String, ChildInformationTable> childInfoMapWhichIsExistInDB;
        List<ChildInformationTable> childInformationTableWhichNotExistInDB;
        List<String> identities = childInformationTables.stream()
                .map(ChildInformationTable::getIdentity)
                .toList();

        childInfoMapWhichIsExistInDB = childInfoMapper.selectByChildIdentities(identities)
                .stream()
                .collect(Collectors.toMap(ChildInformationTable::getIdentity, childInformationTable -> childInformationTable));

        childInformationTableWhichNotExistInDB = childInformationTables
                .stream()
                .filter(childInformationTable -> !childInfoMapWhichIsExistInDB.containsKey(childInformationTable.getIdentity()))
                .toList();

        if (!childInformationTableWhichNotExistInDB.isEmpty()) {
            childInfoMapper.insert(childInformationTableWhichNotExistInDB);
        }

        childInformationTables.stream()
                .filter(childInformationTable -> childInfoMapWhichIsExistInDB.containsKey(childInformationTable.getIdentity()))
                .map(info -> EntityUtils.extractDiffChildInfoAttributeExceptId(childInfoMapWhichIsExistInDB.get(info.getIdentity()), info))
                .filter(childInformationTable -> !EntityUtils.isEmptyExceptId(childInformationTable))
                .forEach(childInfoMapper::update);
        return Stream.concat(childInformationTableWhichNotExistInDB.stream(), childInfoMapWhichIsExistInDB.values().stream())
                .collect(Collectors.toMap(ChildInformationTable::getIdentity, ChildInformationTable::getId));
    }

    private Map<String, Long> saveInspectInfos(List<InspectInformationTable> inspectInformationTableList, final Long userId) {
        // 查询条件
        List<InspectInformationTable> conditions = inspectInformationTableList.stream()
                .map(inspectInformationTable -> {
                    InspectInformationTable condition = new InspectInformationTable();
                    condition.setInspectTime(inspectInformationTable.getInspectTime());
                    condition.setChildIdentity(inspectInformationTable.getChildIdentity());
                    condition.setUserId(userId);
                    return condition;
                })
                .toList();

        // 获取在数据库的数据
        Map<Pair<String, Integer>, InspectInformationTable> existedData = inspectInfoMapper.selectByChildIdentityAndInspectTime(conditions)
                .stream()
                .collect(Collectors.toMap(
                                info -> Pair.create(info.getChildIdentity(), new DateTime(info.getInspectTime()).getYear())
                                , info -> info
                        )
                );

        // 获取在数据库中不存在的数据
        List<InspectInformationTable> dataThatNotInDB = inspectInformationTableList.stream()
                .filter(info -> !existedData.containsKey(Pair.create(info.getChildIdentity(), new DateTime(info.getInspectTime()).getYear())))
                .toList();

        // 存入在数据库中不存在的数据
        if (!dataThatNotInDB.isEmpty())
            inspectInfoMapper.insert(dataThatNotInDB);


        // 修改在数据库中已存在的数据
        List<InspectInformationTable> dataThatInDB = inspectInformationTableList.stream()
                .filter(info -> existedData.containsKey(Pair.create(info.getChildIdentity(), new DateTime(info.getInspectTime()).getYear())))
                .map(datum -> {
                    InspectInformationTable oldDatum = existedData.get(Pair.create(datum.getChildIdentity(), new DateTime(datum.getInspectTime()).getYear()));
                    return EntityUtils.extractNotExistedInspectInfoAttributeInDB(oldDatum, datum);
                })
                .filter(datum -> !EntityUtils.isEmptyExceptId(datum))
                .toList();
        dataThatInDB.forEach(inspectInfoMapper::update);

        // 返回identity与id的对应关系
        ArrayList<InspectInformationTable> r = new ArrayList<>();
        r.addAll(dataThatNotInDB);
        r.addAll(existedData.values());
        return r.stream().collect(Collectors.toMap(InspectInformationTable::getChildIdentity, InspectInformationTable::getId));
    }

}
