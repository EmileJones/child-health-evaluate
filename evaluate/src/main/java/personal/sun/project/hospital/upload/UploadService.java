package personal.sun.project.hospital.upload;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import personal.sun.project.hospital.entity.inspect.ChildInformation;
import personal.sun.project.hospital.entity.table.UploadStatusTable;
import personal.sun.project.hospital.service.IChildrenDBService;
import personal.sun.project.hospital.service.IUploadService;

import java.util.List;

@Service
public class UploadService implements IUploadService {
    @Autowired
    private IChildrenDBService db;

    @Override
    public List<ChildInformation> getNeedUploadChildInformation(Integer limit, Long userId) {
        UploadStatusTable condition = new UploadStatusTable();
        condition.setNeedUpload(true);
        condition.setStatus(UploadStatusTable.INIT);
        List<ChildInformation> select = db.selectChildrenInformationByUploadStatus(condition, userId);
        if (select.size() > limit)
            select = select.subList(0, limit);
        return select;
    }

    @Override
    public List<ChildInformation> getUploadExceptionChildInformation(Integer offset, Integer limit, Long userId) {
        UploadStatusTable condition = new UploadStatusTable();
        condition.setStatus(UploadStatusTable.EXCEPTION);
        List<ChildInformation> select = db.selectChildrenInformationByUploadStatus(condition, userId);
        if (select.size() > limit)
            select = select.subList(offset, limit);
        return select;
    }

    @Override
    public List<ChildInformation> getHaveNotArchiveChildInformation(Integer offset, Integer limit, Long userId) {
        UploadStatusTable condition = new UploadStatusTable();
        condition.setStatus(UploadStatusTable.CAN_NOT_CREATE_ARCHIVE);
        List<ChildInformation> select = db.selectChildrenInformationByUploadStatus(condition, userId);
        if (select.size() > limit)
            select = select.subList(offset, limit);
        return select;
    }

    @Override
    public void updateStatus(List<UploadStatusTable> uploadStatus, Long userId) {
        db.updateUploadStatus(uploadStatus, userId);
    }
}
