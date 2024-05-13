package personal.sun.project.hospital.entity.table;

public class UploadStatusTable {
    private Long inspectId;
    private Integer status;
    private Boolean needUpload;
    private String message;
    private String childIdentity;

    public String getChildIdentity() {
        return childIdentity;
    }

    public void setChildIdentity(String childIdentity) {
        this.childIdentity = childIdentity;
    }

    public Long getInspectId() {
        return inspectId;
    }

    public void setInspectId(Long inspectId) {
        this.inspectId = inspectId;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Boolean getNeedUpload() {
        return needUpload;
    }

    public void setNeedUpload(Boolean needUpload) {
        this.needUpload = needUpload;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    @Override
    public String toString() {
        return "UploadStatusTable{" +
                "inspectId=" + inspectId +
                ", status=" + status +
                ", needUpload=" + needUpload +
                ", message='" + message + '\'' +
                ", childIdentity='" + childIdentity + '\'' +
                '}';
    }
}
