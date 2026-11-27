package cn.xiaonan.aigc.biz.service.impl;

import cn.xiaonan.aigc.biz.entity.AigcModel;
import cn.xiaonan.aigc.biz.mapper.AigcModelMapper;
import cn.xiaonan.aigc.biz.service.AigcModelService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * 模型 Service 实现。
 *
 * @since 2026/3/24
 */
@Service
public class AigcModelServiceImpl extends ServiceImpl<AigcModelMapper, AigcModel> implements AigcModelService {
}
