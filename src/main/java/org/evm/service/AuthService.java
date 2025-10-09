package org.evm.service;

import org.evm.domain.dto.request.AuthRequest;
import org.evm.domain.dto.response.AuthResponse;
import org.evm.lib.api.ApiResponse;
import org.evm.lib.base.dto.BaseResponse;

public interface AuthService {
    AuthResponse login(AuthRequest authRequest);
    BaseResponse<AuthResponse> logout();
}
