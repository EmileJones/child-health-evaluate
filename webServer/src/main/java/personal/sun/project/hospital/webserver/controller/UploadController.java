package personal.sun.project.hospital.webserver.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import personal.sun.project.hospital.entity.inspect.ChildInformation;
import personal.sun.project.hospital.entity.table.UploadStatusTable;
import personal.sun.project.hospital.service.IChildrenDBService;
import personal.sun.project.hospital.webserver.entity.vo.R;
import personal.sun.project.hospital.webserver.utilities.AuthenticateUtil;

import java.util.ArrayList;
import java.util.List;

@RestController
public class UploadController {
    private static final Logger logger = LoggerFactory.getLogger(UploadController.class);

    @Autowired
    private IChildrenDBService db;

    @GetMapping("/upload")
    public R getShouldUploadInformation(@RequestBody Integer limit, @RequestBody List<UploadStatusTable> uploadStatus) {
        Long userId = AuthenticateUtil.getUserId();
        if (!uploadStatus.isEmpty()) {
            db.updateUploadStatus(uploadStatus, AuthenticateUtil.getUserId());
        }
        if (limit == 0) {
            List<ChildInformation> allDataOfChildrenByYear = db.getNeedUploadChildrenInformation(limit, userId);
            return R.success(allDataOfChildrenByYear);
        }
        return R.success(new ArrayList<>());
    }
}
