package personal.sun.project.hospital.webserver.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import personal.sun.project.hospital.entity.inspect.ChildInformation;
import personal.sun.project.hospital.entity.table.UploadStatusTable;
import personal.sun.project.hospital.upload.UploadService;
import personal.sun.project.hospital.webserver.entity.vo.R;
import personal.sun.project.hospital.webserver.entity.vo.UploadData;
import personal.sun.project.hospital.webserver.utilities.AuthenticateUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@RestController
public class UploadController {
    private static final Logger logger = LoggerFactory.getLogger(UploadController.class);

    @Autowired
    private UploadService service;

    @PostMapping("/upload")
    public R getShouldUploadInformation(@RequestBody UploadData uploadData) {
        Integer limit = uploadData.getLimit();
        List<UploadStatusTable> uploadStatus = uploadData.getUploadStatus();
        Objects.requireNonNull(limit, "Limit must not be null");
        Objects.requireNonNull(uploadStatus, "UploadStatus must not be null");
        Long userId = AuthenticateUtil.getUserId();
        if (!uploadStatus.isEmpty()) {
            service.updateStatus(uploadStatus, AuthenticateUtil.getUserId());
        }
        if (limit == 0)
            return R.success(new ArrayList<>());
        List<ChildInformation> allDataOfChildrenByYear = service.getNeedUploadChildInformation(limit, userId);
        return R.success(allDataOfChildrenByYear);
    }

    @GetMapping("/upload")
    public R getUploadInformationByCondition() {
        List<ChildInformation> haveException = service.getUploadExceptionChildInformation(0, Integer.MAX_VALUE, AuthenticateUtil.getUserId());
        List<ChildInformation> haveNotArchive = service.getHaveNotArchiveChildInformation(0, Integer.MAX_VALUE, AuthenticateUtil.getUserId());
        ArrayList<ChildInformation> childInformations = new ArrayList<>();
        childInformations.addAll(haveException);
        childInformations.addAll(haveNotArchive);
        return R.success(childInformations);
    }
}
