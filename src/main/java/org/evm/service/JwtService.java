package org.evm.service;

import io.jsonwebtoken.Claims;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.evm.domain.constant.JwtTokenType;
import org.evm.domain.other.AccountClaims;
import org.springframework.security.core.Authentication;

import java.util.EnumMap;
import java.util.List;
import java.util.Optional;

public interface JwtService {
    String generateToken(Authentication authentication, JwtTokenType tokenType);

    Claims generateClaims(AccountClaims claimInfo);

    String generateToken(String username, List<String> role, JwtTokenType tokenType);

    String generateToken(AccountClaims Claims);

    Optional<AccountClaims> getAccountClaimsFromJwt(String token, JwtTokenType tokenType);

    Optional<AccountClaims> getAccountClaimsFromJwt(EnumMap<JwtTokenType, Cookie> cookieEnumMap);

    Cookie tokenCookieWarp(String token, JwtTokenType tokenType);

    void removeAuthToken(HttpServletRequest request, HttpServletResponse response);

    void removeAuthToken(Cookie cookie, HttpServletResponse response);

    boolean isTokenValid(String token, JwtTokenType tokenType);
}
