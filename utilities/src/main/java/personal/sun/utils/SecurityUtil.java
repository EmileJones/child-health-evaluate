package personal.sun.utils;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class SecurityUtil {
    private static final MessageDigest md5Digest;

    static {
        try {
            md5Digest = MessageDigest.getInstance("MD5");
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("unknown exception", e);
        }
    }

    public static byte[] md5(final byte[] source) {
        return md5Digest.digest(source);
    }
}
