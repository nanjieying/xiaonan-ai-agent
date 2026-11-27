package cn.xiaonan.aigc.biz.service.impl;

import cn.xiaonan.aigc.biz.entity.AigcConversation;
import cn.xiaonan.aigc.biz.mapper.AigcConversationMapper;
import cn.xiaonan.aigc.biz.service.AigcConversationService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * 对话窗口 Service 实现。
 *
 * @since 2026/3/24
 */
@Service
public class AigcConversationServiceImpl extends ServiceImpl<AigcConversationMapper, AigcConversation> implements AigcConversationService {
}
