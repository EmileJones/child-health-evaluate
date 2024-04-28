package personal.sun.project.hospital.webserver.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;
import personal.sun.project.hospital.entity.inspect.ChildInformation;
import personal.sun.project.hospital.service.IChildrenDBService;
import personal.sun.project.hospital.webserver.entity.vo.R;
import personal.sun.project.hospital.webserver.utilities.AuthenticateUtil;

import java.util.ArrayList;
import java.util.List;

@RestController("/update")
public class UpdateController {
    private final static Logger logger = LoggerFactory.getLogger(UpdateController.class);
    @Autowired
    private IChildrenDBService db;

    @GetMapping("identity/{identity}")
    public R getChildByIdentity(@PathVariable("identity") String identity) {
        List<ChildInformation> data = db.getAllDataOfChildrenByIdentity(List.of(identity), AuthenticateUtil.getUserId());
        if (!data.isEmpty())
            return R.success(data.get(0));
        return R.success(new ArrayList<>());
    }

    @GetMapping("name/{name}")
    public R getChildByName(@PathVariable("name") String name) {
        List<ChildInformation> data = db.getAllDataOfChildrenByName(name, AuthenticateUtil.getUserId());
        return R.success(data);
    }

    @PutMapping
    public R update(List<ChildInformation> needUpdate) {
        for (ChildInformation datum : needUpdate)
            db.updateChild(datum);
        return R.success(needUpdate);
    }
}
