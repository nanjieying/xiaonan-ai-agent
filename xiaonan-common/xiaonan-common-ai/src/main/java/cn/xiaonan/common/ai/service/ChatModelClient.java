package cn.xiaonan.common.ai.service;

import cn.xiaonan.common.ai.model.AiChatRequest;
import cn.xiaonan.common.ai.model.AiChatResponse;

/**
 * 聊天模型客户端接口。
 *
 * @since 2026/3/24
 */
public interface ChatModelClient {

    /**
     * 发起聊天请求。
     */
    AiChatResponse chat(AiChatRequest request);
}
