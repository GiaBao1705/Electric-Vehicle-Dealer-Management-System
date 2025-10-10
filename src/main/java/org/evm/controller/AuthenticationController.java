package org.evm.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.evm.domain.dto.request.AuthRequest;
import org.evm.domain.dto.response.AuthResponse;
import org.evm.lib.api.ApiResponse;
import org.evm.lib.api.Responses;
import org.evm.lib.base.dto.BaseResponse;
import org.evm.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping(path = "auth")
@Tag(name = "Authentication", description = "Authentication and authorization endpoints")
public class AuthenticationController {

    private final AuthService authService;

//    @PostMapping("/login")
//    @Operation(
//            summary = "Login with username and password"
//    )
//    public ResponseEntity<BaseResponse<AuthResponse>> login(@Valid @RequestBody AuthRequest request) {
//        var result = authService.login(request);
//        return ResponseEntity.status(result.getSuccess()).body(result);
//    }

    @PostMapping("/login")
    @Operation(
            summary = "Login with username and password"
    )
    public ResponseEntity<ApiResponse<AuthResponse>> loginV2(@Valid @RequestBody AuthRequest request) {
        var result = authService.login(request);
        return Responses.ok(result, "Login successful");

    }

    @PostMapping("/logout")
    @Operation(
            summary = "Logout the current user"
    )
    public ResponseEntity<ApiResponse<AuthResponse>> logout() {
        var result = authService.logout();
        return Responses.<AuthResponse>with(HttpStatus.OK).body(result);
    }
}
