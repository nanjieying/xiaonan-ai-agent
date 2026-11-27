package cn.xiaonan.aigc.biz.mapper;

import cn.xiaonan.aigc.biz.entity.AigcConversation;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 对话窗口 Mapper。
 *
 * @since 2026/3/24
 */
@Mapper
public interface AigcConversationMapper extends BaseMapper<AigcConversation> {
}
