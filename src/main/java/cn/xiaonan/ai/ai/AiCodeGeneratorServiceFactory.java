package cn.xiaonan.ai.ai;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.service.AiServices;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 专注和坚持才能胜利
 *
 * @Author xiaonan
 * @Date 2026/1/11 0:40
 * @Version 1.0
 * @Description
 */
@Configuration
public class AiCodeGeneratorServiceFactory {
    
    @Bean
    public AiCodeGeneratorService aiCodeGeneratorService(ChatModel chatModel) {
        return AiServices.create(AiCodeGeneratorService.class, chatModel);
    }
}