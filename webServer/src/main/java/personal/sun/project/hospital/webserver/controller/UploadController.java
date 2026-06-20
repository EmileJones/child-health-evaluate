package personal.sun.project.hospital.webserver.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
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
import java.util.Objects;

@Tag(name = "上传")
@RestController
public class UploadController {
    private static final Logger logger = LoggerFactory.getLogger(UploadController.class);

    @Autowired
    private UploadService service;

    @Operation(summary = "获取待上传数据", description = "提交上传状态并获取下一批需要上传的儿童信息。")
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

    @Operation(summary = "查询上传异常数据", description = "查询当前用户需要处理的上传异常或未建档儿童信息。")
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
