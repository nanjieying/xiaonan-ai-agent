package cn.xiaonan.auth.service;

import cn.xiaonan.auth.domain.model.AuthUserProfile;
import cn.xiaonan.auth.model.request.AuthLoginRequest;
import cn.xiaonan.auth.model.response.AuthCurrentUserResponse;
import cn.xiaonan.auth.model.response.AuthLoginResponse;
import java.util.Optional;

/**
 * 认证 Service 接口。
 *
 * @since 2026/3/24
 */
public interface AuthService {

    AuthLoginResponse login(AuthLoginRequest request);

    void logout();

    AuthCurrentUserResponse currentUser();

    Optional<AuthUserProfile> findByUserId(String userId);
}
