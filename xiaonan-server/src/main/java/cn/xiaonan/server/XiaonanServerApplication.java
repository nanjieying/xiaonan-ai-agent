package cn.xiaonan.server;

import org.apache.ibatis.annotations.Mapper;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.scheduling.annotation.EnableAsync;

/**
 * 服务端启动入口。
 *
 * @since 2026/3/24
 */
@SpringBootApplication(scanBasePackages = "cn.xiaonan")
@ConfigurationPropertiesScan(basePackages = "cn.xiaonan")
@MapperScan(basePackages = "cn.xiaonan", annotationClass = Mapper.class)
@EnableAsync
public class XiaonanServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(XiaonanServerApplication.class, args);
    }
}
