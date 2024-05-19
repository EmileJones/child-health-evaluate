package personal.sun.project.hospital.webserver.entity.vo;

import personal.sun.project.hospital.entity.table.UploadStatusTable;

import java.util.List;

public class UploadData {
    private Integer limit;
    private List<UploadStatusTable> uploadStatus;

    public Integer getLimit() {
        return limit;
    }

    public void setLimit(Integer limit) {
        this.limit = limit;
    }

    public List<UploadStatusTable> getUploadStatus() {
        return uploadStatus;
    }

    public void setUploadStatus(List<UploadStatusTable> uploadStatus) {
        this.uploadStatus = uploadStatus;
    }

    @Override
    public String toString() {
        return "UploadData{" +
                "limit=" + limit +
                ", uploadStatus=" + uploadStatus +
                '}';
    }
}
