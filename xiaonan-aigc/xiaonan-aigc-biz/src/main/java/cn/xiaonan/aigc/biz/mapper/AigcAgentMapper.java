package cn.xiaonan.aigc.biz.mapper;

import cn.xiaonan.aigc.biz.entity.AigcAgent;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * Agent 数据访问接口。
 *
 * @since 2026/3/24
 */
@Mapper
public interface AigcAgentMapper extends BaseMapper<AigcAgent> {
}
