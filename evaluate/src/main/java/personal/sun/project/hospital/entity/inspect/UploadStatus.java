package personal.sun.project.hospital.entity.inspect;

public class UploadStatus {
    public static final int INIT = 0;
    public static final int EXCEPTION = 1;
    public static final int SUCCESS_UPLOADED = 2;
    public static final int ALREADY_UPLOADED = 3;
    public static final int CAN_NOT_CREATE_ARCHIVE = 4;
    public static final int DO_NOT_ATTEND_INSPECT = 5;

    private int status;
    private boolean needUpload;
    private String message;

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public boolean isNeedUpload() {
        return needUpload;
    }

    public void setNeedUpload(boolean needUpload) {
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
        return "UploadStatus{" +
                "status=" + status +
                ", needUpload=" + needUpload +
                ", message='" + message + '\'' +
                '}';
    }
}
