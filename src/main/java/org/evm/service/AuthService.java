package org.evm.service;

import org.evm.domain.dto.request.AuthRequest;
import org.evm.domain.dto.response.AuthResponse;

public interface AuthService {
    AuthResponse login(AuthRequest authRequest);
    AuthResponse logout();
}
