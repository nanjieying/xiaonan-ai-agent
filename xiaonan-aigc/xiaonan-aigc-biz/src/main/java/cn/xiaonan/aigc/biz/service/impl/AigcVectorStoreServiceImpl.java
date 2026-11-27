package cn.xiaonan.aigc.biz.service.impl;

import cn.xiaonan.aigc.biz.entity.AigcVectorStore;
import cn.xiaonan.aigc.biz.mapper.AigcVectorStoreMapper;
import cn.xiaonan.aigc.biz.service.AigcVectorStoreService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * 向量库 Service 实现。
 *
 * @since 2026/3/24
 */
@Service
public class AigcVectorStoreServiceImpl extends ServiceImpl<AigcVectorStoreMapper, AigcVectorStore> implements AigcVectorStoreService {
}
