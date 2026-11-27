package cn.xiaonan.aigc.biz.mapper;

import cn.xiaonan.aigc.biz.entity.AigcVectorStore;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 向量库 Mapper。
 *
 * @since 2026/3/24
 */
@Mapper
public interface AigcVectorStoreMapper extends BaseMapper<AigcVectorStore> {
}
