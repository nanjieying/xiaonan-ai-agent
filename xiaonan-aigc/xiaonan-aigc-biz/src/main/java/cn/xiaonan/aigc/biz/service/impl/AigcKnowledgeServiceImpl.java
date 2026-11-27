package cn.xiaonan.aigc.biz.service.impl;

import cn.xiaonan.aigc.biz.entity.AigcKnowledge;
import cn.xiaonan.aigc.biz.mapper.AigcKnowledgeMapper;
import cn.xiaonan.aigc.biz.service.AigcKnowledgeService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * 知识库 Service 实现。
 *
 * @since 2026/3/24
 */
@Service
public class AigcKnowledgeServiceImpl extends ServiceImpl<AigcKnowledgeMapper, AigcKnowledge> implements AigcKnowledgeService {
}
