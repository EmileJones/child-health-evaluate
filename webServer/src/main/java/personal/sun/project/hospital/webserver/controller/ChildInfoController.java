package personal.sun.project.hospital.webserver.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import personal.sun.project.hospital.entity.inspect.ChildInformation;
import personal.sun.project.hospital.service.IChildrenDBService;
import personal.sun.project.hospital.webserver.entity.vo.R;
import personal.sun.project.hospital.webserver.utilities.AuthenticateUtil;

import java.util.List;

@Tag(name = "儿童信息维护")
@RestController()
@RequestMapping("/update")
public class ChildInfoController {
    private final static Logger logger = LoggerFactory.getLogger(ChildInfoController.class);
    @Autowired
    private IChildrenDBService db;

    @Operation(summary = "按身份证查询儿童信息")
    @GetMapping("/identity/{identity}")
    public R getChildByIdentity(@PathVariable("identity") String identity) {
        List<ChildInformation> data = db.getAllDataOfChildrenByIdentity(List.of(identity), AuthenticateUtil.getUserId());
        if (!data.isEmpty())
            return R.success(data.get(0));
        return R.success();
    }

    @Operation(summary = "按姓名查询儿童信息")
    @GetMapping("/name/{name}")
    public R getChildByName(@PathVariable("name") String name) {
        List<ChildInformation> data = db.getAllDataOfChildrenByName(name, AuthenticateUtil.getUserId());
        return R.success(data);
    }

    @Operation(summary = "批量更新儿童信息")
    @PutMapping
    public R update(List<ChildInformation> needUpdate) {
        for (ChildInformation datum : needUpdate)
            db.updateChild(datum);
        return R.success(needUpdate);
    }
}
