package personal.sun.project.hospital.configuration;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Configuration;

/**
 * @author sunhongfei
 */
@Configuration
@MapperScan("personal.sun.project.hospital.mysqldb")
public class MybatisConfiguration {
}
