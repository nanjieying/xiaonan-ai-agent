package cn.xiaonan.core.chat.service;

import cn.xiaonan.core.chat.model.request.AgentChatStreamRequest;
import cn.xiaonan.core.chat.model.request.ChatCompletionRequest;
import org.springframework.http.codec.ServerSentEvent;
import reactor.core.publisher.Flux;

/**
 * Agent 对话运行时服务。
 *
 * @since 2026/3/24
 */
public interface AgentChatRuntimeService {

    /**
     * 创建一次统一聊天补全流。
     */
    Flux<ServerSentEvent<String>> streamChatCompletion(ChatCompletionRequest request);

    /**
     * 发起流式对话。
     */
    Flux<ServerSentEvent<String>> streamChat(String agentId, AgentChatStreamRequest request);
}
