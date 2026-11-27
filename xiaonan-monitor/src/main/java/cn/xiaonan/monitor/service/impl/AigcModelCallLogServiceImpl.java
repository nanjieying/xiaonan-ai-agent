package cn.xiaonan.monitor.service.impl;

import cn.xiaonan.monitor.entity.AigcModelCallLog;
import cn.xiaonan.monitor.mapper.AigcModelCallLogMapper;
import cn.xiaonan.monitor.service.AigcModelCallLogService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * 模型调用日志 Service 实现。
 *
 * @since 2026/9/26
 */
@Service
public class AigcModelCallLogServiceImpl
        extends ServiceImpl<AigcModelCallLogMapper, AigcModelCallLog>
        implements AigcModelCallLogService {
}
