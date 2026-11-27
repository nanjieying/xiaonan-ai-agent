package cn.xiaonan.common.ai.service;

import cn.xiaonan.common.ai.model.AiEmbeddingRequest;
import cn.xiaonan.common.ai.model.AiEmbeddingResponse;

/**
 * 向量模型客户端接口。
 *
 * @since 2026/3/24
 */
public interface EmbeddingModelClient {

    /**
     * 执行向量化。
     */
    AiEmbeddingResponse embed(AiEmbeddingRequest request);
}
