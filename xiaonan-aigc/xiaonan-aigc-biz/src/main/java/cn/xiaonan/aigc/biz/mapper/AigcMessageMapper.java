package cn.xiaonan.aigc.biz.mapper;

import cn.xiaonan.aigc.biz.entity.AigcMessage;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 消息 Mapper。
 *
 * @since 2026/3/24
 */
@Mapper
public interface AigcMessageMapper extends BaseMapper<AigcMessage> {
}
