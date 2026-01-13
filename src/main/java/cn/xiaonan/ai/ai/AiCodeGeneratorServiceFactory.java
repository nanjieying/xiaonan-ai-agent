package cn.xiaonan.ai.ai;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.StreamingChatModel;
import dev.langchain4j.service.AiServices;
import jakarta.annotation.Resource;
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
    
    @Resource
    private StreamingChatModel streamingChatModel;
    
    @Resource
    private ChatModel chatModel;
    
    @Bean
    public AiCodeGeneratorService aiCodeGeneratorService() {
        return AiServices.builder(AiCodeGeneratorService.class)
                .chatModel(chatModel)
                .streamingChatModel(streamingChatModel)
                .build();
    }
}