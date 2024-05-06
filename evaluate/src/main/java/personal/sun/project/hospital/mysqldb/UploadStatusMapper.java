package personal.sun.project.hospital.mysqldb;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import personal.sun.project.hospital.entity.table.UploadStatusTable;

import java.util.List;

@Mapper
public interface UploadStatusMapper {
    int insert(@Param("t") List<UploadStatusTable> t);

    List<UploadStatusTable> selectByInspectId(@Param("inspectId") List<Long> inspectId);

    int update(@Param("t") UploadStatusTable t);

    List<UploadStatusTable> select(@Param("condition") UploadStatusTable condition);
}
