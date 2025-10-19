package org.evm.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.evm.domain.constant.JwtTokenType;
import org.evm.service.JwtService;
import org.evm.service.implement.UserDetailServiceImpl;
import org.evm.util.TokenUtils;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Slf4j
@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final UserDetailServiceImpl userDetailService;
    private final JwtService jwtService;

    @Override
    protected void doFilterInternal(@NonNull HttpServletRequest request,
                                    @NonNull HttpServletResponse response,
                                    @NonNull FilterChain filterChain) throws ServletException, IOException {
        String path = request.getRequestURI();
        String accessToken = TokenUtils.getTokenFromHeader(request);

        if (accessToken == null) {
            log.debug("[JWT] No Authorization header for path {}", path);
            filterChain.doFilter(request, response);
            return;
        }

        log.debug("[JWT] Authorization header detected for path {}", path);

        if (accessToken != null) {
            var accountClaims = jwtService.getAccountClaimsFromJwt(accessToken, JwtTokenType.ACCESS_TOKEN);
            if (accountClaims.isPresent()) {
                var claims = accountClaims.get();
                log.debug("[JWT] Token valid for user {} roles {}", claims.getUsername(), claims.getRoles());
                var userDetails = userDetailService.loadUserByUsername(claims.getUsername());
                UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(
                        userDetails, null, userDetails.getAuthorities());
                authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                SecurityContextHolder.getContext().setAuthentication(authenticationToken);
            } else {
                log.debug("[JWT] Token invalid or expired for path {}", path);
            }
        }
        filterChain.doFilter(request, response);
    }
}