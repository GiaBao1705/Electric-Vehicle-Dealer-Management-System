package org.evm.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.evm.domain.dto.auth.request.AuthRequest;
import org.evm.domain.dto.auth.response.AuthResponse;
import org.evm.lib.base.dto.BaseResponse;
import org.evm.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping(path = "auth")
@Tag(name = "Authentication", description = "Authentication and authorization endpoints")
public class AuthenticationController {

    private final AuthService authService;

    @Operation(
            summary = "Login with username and password",
            description = "Authenticate user with username/password and return JWT tokens."
    )
    @PostMapping("/login")
    public ResponseEntity<BaseResponse<AuthResponse>> login(@Valid @RequestBody AuthRequest request) {
        var response = authService.login(request);
        return ResponseEntity.status(response.getStatus()).body(response);
    }
}
