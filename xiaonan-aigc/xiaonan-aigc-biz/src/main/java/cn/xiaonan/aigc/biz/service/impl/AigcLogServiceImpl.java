package cn.xiaonan.aigc.biz.service.impl;

import cn.xiaonan.aigc.biz.entity.AigcLog;
import cn.xiaonan.aigc.biz.mapper.AigcLogMapper;
import cn.xiaonan.aigc.biz.service.AigcLogService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * 日志 Service 实现。
 *
 * @since 2026/3/24
 */
@Service
public class AigcLogServiceImpl extends ServiceImpl<AigcLogMapper, AigcLog> implements AigcLogService {
}
