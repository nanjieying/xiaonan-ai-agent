package cn.xiaonan.ai;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("cn.xiaonan.ai.mapper")
public class XiaonanAiAgentApplication {
    
    // 启动程序
    public static void main(String[] args) {
        SpringApplication.run(XiaonanAiAgentApplication.class, args);
    }
    
}
