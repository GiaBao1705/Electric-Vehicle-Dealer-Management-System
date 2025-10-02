package org.evm.service;

import org.evm.domain.dto.auth.request.AuthRequest;
import org.evm.domain.dto.auth.response.AuthResponse;
import org.evm.lib.base.dto.BaseResponse;

public interface AuthService {
    BaseResponse<AuthResponse> login(AuthRequest authRequest);
    BaseResponse<AuthResponse> logout();
}
