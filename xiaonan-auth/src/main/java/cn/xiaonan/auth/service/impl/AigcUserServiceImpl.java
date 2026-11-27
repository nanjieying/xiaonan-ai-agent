package cn.xiaonan.auth.service.impl;

import cn.xiaonan.auth.entity.AigcUser;
import cn.xiaonan.auth.mapper.AigcUserMapper;
import cn.xiaonan.auth.service.AigcUserService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * 用户 Service 实现。
 *
 * @since 2026/3/24
 */
@Service
public class AigcUserServiceImpl extends ServiceImpl<AigcUserMapper, AigcUser> implements AigcUserService {
}
