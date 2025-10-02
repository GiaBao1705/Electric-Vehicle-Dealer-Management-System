package org.evm.service.implement;

import lombok.RequiredArgsConstructor;
import org.evm.domain.constant.JwtTokenType;
import org.evm.domain.dto.auth.request.AuthRequest;
import org.evm.domain.dto.auth.response.AuthResponse;
import org.evm.lib.ErrorCode;
import org.evm.lib.base.dto.BaseResponse;
import org.evm.repository.AccountRepository;
import org.evm.service.AuthService;
import org.evm.service.JwtService;
import org.evm.util.AuthUtils;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.util.EnumMap;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final AccountRepository accountRepository;
    private final AuthenticationManager authenticationManager;
    private final AuthUtils authUtils;
    private final JwtService jwtService;

    public BaseResponse<AuthResponse> login(AuthRequest request) {
        try {
            var authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));
            SecurityContextHolder.getContext().setAuthentication(authentication);
            var account = authUtils.getUserAccountFromAuthentication();
            var tokenMap = new EnumMap<JwtTokenType, String>(JwtTokenType.class);
            UserDetails user = (UserDetails) authentication.getPrincipal();
            List<String> roleNames = account.getAccountRoles().stream()
                    .map(ur -> ur.getRole().getName())
                    .toList();
            var accessToken = jwtService.generateToken(user.getUsername(), roleNames, JwtTokenType.ACCESS_TOKEN);
            tokenMap.put(JwtTokenType.ACCESS_TOKEN, accessToken);

            AuthResponse response = new AuthResponse(accessToken, roleNames);
            return BaseResponse.success("Login successful", response);

        } catch (BadCredentialsException e) {
            return BaseResponse.failure(ErrorCode.INVALID_CREDENTIALS);
        } catch (Exception e) {
            return BaseResponse.failure(ErrorCode.INTERNAL_SERVER_ERROR);
        }
    }

    @Override
    public BaseResponse<AuthResponse> logout() {
        return BaseResponse.success("Logout successful", null);
    }
}
