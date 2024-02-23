package personal.sun.project.hosptial.utils;

import com.google.gson.Gson;

public class JsonUtil {
    private static Gson json = new Gson();

    public static String toJson(Object obj) {
        return json.toJson(obj);
    }

    public static <T> T parseJson(String jsonStr, Class<T> clazz) {
        return json.fromJson(jsonStr, clazz);
    }
}
