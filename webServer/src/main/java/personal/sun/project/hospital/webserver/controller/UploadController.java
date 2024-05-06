package personal.sun.project.hospital.webserver.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import personal.sun.project.hospital.entity.inspect.ChildInformation;
import personal.sun.project.hospital.entity.table.UploadStatusTable;
import personal.sun.project.hospital.service.IChildrenDBService;
import personal.sun.project.hospital.webserver.utilities.AuthenticateUtil;

import java.util.List;

@RestController
public class UploadController {
    private static final Logger logger = LoggerFactory.getLogger(UploadController.class);

    @Autowired
    private IChildrenDBService db;

    @GetMapping("/upload")
    public List<ChildInformation> getShouldUploadInformation() {
        List<ChildInformation> allDataOfChildrenByYear = db.getNeedUploadChildrenInformation(2024, AuthenticateUtil.getUserId());
        return allDataOfChildrenByYear;
    }

    @PutMapping("/upload")
    public List<UploadStatusTable> updateUploadStatus(@RequestBody List<UploadStatusTable> uploadStatusTableList) {
        db.updateUploadStatus(uploadStatusTableList, AuthenticateUtil.getUserId());
        List<Long> list = uploadStatusTableList.stream().map(UploadStatusTable::getInspectId).toList();
        return db.selectUploadStatusByInspectId(list, AuthenticateUtil.getUserId());
    }
}
