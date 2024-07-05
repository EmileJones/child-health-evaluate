package personal.sun.project.hospital.webserver.interceptor;

import com.auth0.jwt.exceptions.JWTVerificationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.servlet.HandlerInterceptor;
import personal.sun.project.hospital.entity.User;
import personal.sun.project.hospital.webserver.authenticate.context.AuthenticateContextHolder;
import personal.sun.project.hospital.webserver.entity.vo.R;
import personal.sun.project.hospital.webserver.utilities.TokenUtil;
import personal.sun.utils.JsonUtil;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.nio.charset.StandardCharsets;
import java.util.Objects;

public class TokenInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setCharacterEncoding("UTF-8");

        if (request.getMethod().equals("OPTIONS")) {
            response.setStatus(jakarta.servlet.http.HttpServletResponse.SC_OK);
            return true;
        }

        String token = request.getHeader("token");
        User user;
        if (Objects.isNull(token)) {
            System.err.println(request.getRequestURL());
            response.setStatus(jakarta.servlet.http.HttpServletResponse.SC_UNAUTHORIZED);
            response.getOutputStream().write(JsonUtil.toJson(R.nonAuthenticate("未登录")).getBytes(StandardCharsets.UTF_8));
            return false;
        }

        try {
            user = TokenUtil.parseToken(token);
        } catch (JWTVerificationException e) {
            response.setStatus(HttpStatus.UNAUTHORIZED.value());
            response.getOutputStream().write(JsonUtil.toJson(R.nonAuthenticate(e.getMessage())).getBytes(StandardCharsets.UTF_8));
            return false;
        }

        AuthenticateContextHolder.getContext().set(user);
        return true;
    }
}
