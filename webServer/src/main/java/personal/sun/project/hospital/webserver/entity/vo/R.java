package personal.sun.project.hospital.webserver.entity.vo;

import org.springframework.http.HttpStatus;

import java.util.HashMap;

public class R extends HashMap<String, Object> {

    private R() {

    }

    public static R success() {
        R r = new R();
        r.put("code", HttpStatus.OK.value());
        r.put("msg", "ok");
        return r;
    }

    public static R success(String msg) {
        R r = new R();
        r.put("code", HttpStatus.OK.value());
        r.put("msg", msg);
        return r;
    }

    public static R success(Object datum) {
        R r = new R();
        r.put("code", HttpStatus.OK.value());
        r.put("msg", "ok");
        r.put("result", datum);
        return r;
    }

    public static R success(String msg, Object datum) {
        R success = success(msg);
        success.put("result", datum);
        return success;
    }

    public static R error(String msg) {
        R r = new R();
        r.put("code", HttpStatus.BAD_REQUEST.value());
        r.put("msg", msg);
        return r;
    }

    public static R error(int code, String msg) {
        R r = new R();
        r.put("code", code);
        r.put("msg", msg);
        return r;
    }

    public static R error(String msg, Object data) {
        R r = new R();
        r.put("code", HttpStatus.BAD_REQUEST.value());
        r.put("msg", msg);
        r.put("result", data);
        return r;
    }


    public static R nonAuthenticate(String msg) {
        R r = new R();
        r.put("code", HttpStatus.UNAUTHORIZED.value());
        r.put("msg", msg);
        return r;
    }

}
