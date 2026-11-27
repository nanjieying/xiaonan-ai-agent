package cn.xiaonan.core.runtime.skill;

import cn.xiaonan.aigc.biz.entity.AigcAgent;
import cn.xiaonan.aigc.biz.entity.AigcKnowledge;
import cn.xiaonan.aigc.biz.entity.AigcSkill;
import java.util.List;

/**
 * Agent Skill 构建上下文。
 *
 * @param agent Agent 配置
 * @param conversationId 会话 ID
 * @param userId 当前用户 ID
 * @param skill Skill 配置
 * @param knowledges 已绑定知识库
 * @since 2026/3/24
 */
public record AgentToolContext(
        AigcAgent agent,
        String conversationId,
        String userId,
        AigcSkill skill,
        List<AigcKnowledge> knowledges
) {
}
