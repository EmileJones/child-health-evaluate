package personal.sun.project.hospital.webserver.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import personal.sun.project.hospital.entity.inspect.ChildInformation;
import personal.sun.project.hospital.service.IChildrenDBService;
import personal.sun.project.hospital.webserver.utilities.AuthenticateUtil;

import java.util.List;

@RestController
public class UploadController {
    @Autowired
    private IChildrenDBService db;

    @GetMapping("/upload")
    public List<ChildInformation> getShouldUploadInformation() {
        List<ChildInformation> allDataOfChildrenByYear = db.getAllDataOfChildrenByYear(2024, AuthenticateUtil.getUserId());
        return allDataOfChildrenByYear;
    }
}
