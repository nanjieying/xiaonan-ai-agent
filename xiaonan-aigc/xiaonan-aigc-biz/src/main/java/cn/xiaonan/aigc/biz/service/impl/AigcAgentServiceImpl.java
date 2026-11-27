package cn.xiaonan.aigc.biz.service.impl;

import cn.xiaonan.aigc.biz.entity.AigcAgent;
import cn.xiaonan.aigc.biz.mapper.AigcAgentMapper;
import cn.xiaonan.aigc.biz.service.AigcAgentService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * Agent 服务实现。
 *
 * @since 2026/3/24
 */
@Service
public class AigcAgentServiceImpl extends ServiceImpl<AigcAgentMapper, AigcAgent> implements AigcAgentService {
}
