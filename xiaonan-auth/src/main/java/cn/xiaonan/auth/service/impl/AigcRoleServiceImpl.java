package cn.xiaonan.auth.service.impl;

import cn.xiaonan.auth.entity.AigcRole;
import cn.xiaonan.auth.mapper.AigcRoleMapper;
import cn.xiaonan.auth.service.AigcRoleService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * 角色 Service 实现。
 *
 * @since 2026/3/24
 */
@Service
public class AigcRoleServiceImpl extends ServiceImpl<AigcRoleMapper, AigcRole> implements AigcRoleService {
}
