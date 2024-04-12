package personal.sun.utils;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class SecurityUtil {
    public static byte[] md5(final byte[] source) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] hashBytes = md.digest(source);
            return hashBytes;
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("unknown exception", e);
        }
    }
}
