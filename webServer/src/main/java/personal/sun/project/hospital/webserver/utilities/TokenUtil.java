package personal.sun.project.hospital.webserver.utilities;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import personal.sun.project.hospital.entity.User;
import personal.sun.project.hosptial.utils.JsonUtil;

import java.util.Date;

public class TokenUtil {
    private static final long EXPIRE_TIME = 24 * 60 * 60 * 1000;
    private static final String TOKEN_SECRET = "123456";


    public static String generateToken(User user) {
        return JWT.create()
                .withClaim("client", "hospital")
                .withExpiresAt(new Date(System.currentTimeMillis() + EXPIRE_TIME))
                .withSubject(JsonUtil.toJson(user))
                .sign(Algorithm.HMAC512(TOKEN_SECRET));
    }

    public static User parseToken(String token) {
        DecodedJWT decodedToken = JWT.require(Algorithm.HMAC512(TOKEN_SECRET))
                .withClaim("client", "hospital")
                .build()
                .verify(token);
        return JsonUtil.parseJson(decodedToken.getSubject(), User.class);
    }
}
