package personal.sun.project.hospital.entity.table;

public class UploadStatusTable {
    public static final int INIT = 0;
    public static final int EXCEPTION = 1;
    public static final int SUCCESS_UPLOADED = 2;
    public static final int ALREADY_UPLOADED = 3;
    public static final int CAN_NOT_CREATE_ARCHIVE = 4;
    public static final int DO_NOT_ATTEND_INSPECT = 5;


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
