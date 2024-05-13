package personal.sun.project.hospital.webserver.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import personal.sun.project.hospital.entity.inspect.ChildInformation;
import personal.sun.project.hospital.entity.table.UploadStatusTable;
import personal.sun.project.hospital.service.IChildrenDBService;
import personal.sun.project.hospital.webserver.entity.vo.R;
import personal.sun.project.hospital.webserver.utilities.AuthenticateUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
public class UploadController {
    private static final Logger logger = LoggerFactory.getLogger(UploadController.class);

    @Autowired
    private IChildrenDBService db;

    @PostMapping("/upload")
    public R getShouldUploadInformation(@RequestBody Map<String, Object> data) {
        Integer limit = (Integer) data.get("limit");
        List<UploadStatusTable> uploadStatus = extractFromMap((List<Map<String, Object>>) data.get("uploadStatus"));
        Long userId = AuthenticateUtil.getUserId();
        if (!uploadStatus.isEmpty()) {
            db.updateUploadStatus(uploadStatus, AuthenticateUtil.getUserId());
        }
        if (limit == 0)
            return R.success(new ArrayList<>());

        List<ChildInformation> allDataOfChildrenByYear = db.getNeedUploadChildrenInformation(limit, userId);
        return R.success(allDataOfChildrenByYear);
    }

    private List<UploadStatusTable> extractFromMap(List<Map<String, Object>> uploadStatus) {
        List<UploadStatusTable> r = new ArrayList<>();
        for (var m : uploadStatus) {
            UploadStatusTable table = new UploadStatusTable();
            table.setStatus((Integer) m.get("status"));
            table.setInspectId(((Integer) m.get("inspectId")).longValue());
            table.setNeedUpload((Boolean) m.get("needUpload"));
            table.setMessage((String) m.get("message"));
            r.add(table);
        }
        return r;
    }
}
