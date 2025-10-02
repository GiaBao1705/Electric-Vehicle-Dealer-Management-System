package org.evm.service.implement;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.evm.repository.AccountRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.transaction.annotation.Transactional;

import java.util.stream.Stream;
import org.evm.domain.entity.AccountRole;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserDetailServiceImpl implements UserDetailsService {

    private final AccountRepository accountRepository;

    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return accountRepository.findByUsername(username)
                .map(user -> new User(
                        user.getUsername(),
                        user.getHashPassword(),
                        (user.getAccountRoles() == null
                                ? Stream.<AccountRole>empty()
                                : user.getAccountRoles().stream())
                                .map(ar -> ar.getRole() != null ? ar.getRole().getCode() : null)
                                .filter(code -> code != null && !code.isBlank())
                                .map(code -> code.startsWith("ROLE_") ? code : "ROLE_" + code)
                                .map(SimpleGrantedAuthority::new)
                                .toList()))
                .orElseThrow(() -> new UsernameNotFoundException("User not found with username: " + username));
    }
}
