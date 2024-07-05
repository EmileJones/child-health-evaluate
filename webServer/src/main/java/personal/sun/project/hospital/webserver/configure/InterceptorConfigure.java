package personal.sun.project.hospital.webserver.configure;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import personal.sun.project.hospital.webserver.interceptor.TokenInterceptor;

@Configuration
public class InterceptorConfigure implements WebMvcConfigurer {
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new TokenInterceptor())
                .addPathPatterns("/**")
                .excludePathPatterns("/login")
                .excludePathPatterns("/error")
                .excludePathPatterns("/free/**");
        WebMvcConfigurer.super.addInterceptors(registry);
    }
}
