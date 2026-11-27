package cn.xiaonan.auth.service.impl;

import cn.xiaonan.auth.entity.AigcUserRole;
import cn.xiaonan.auth.mapper.AigcUserRoleMapper;
import cn.xiaonan.auth.service.AigcUserRoleService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * 用户角色关联 Service 实现。
 *
 * @since 2026/3/24
 */
@Service
public class AigcUserRoleServiceImpl extends ServiceImpl<AigcUserRoleMapper, AigcUserRole> implements AigcUserRoleService {
}
