package com.emnuelht.API.Delivery.Controllers;

import com.emnuelht.API.Delivery.Component.JwtUtil;
import com.emnuelht.API.Delivery.Configuration.AESUtil;
import com.emnuelht.API.Delivery.Custom.CustomUserDetails;
import com.emnuelht.API.Delivery.Entity.UsersEntity;
import com.emnuelht.API.Delivery.Models.Request.LoginRequest;
import com.emnuelht.API.Delivery.Models.Request.RefreshTokenRequest;
import com.emnuelht.API.Delivery.Models.Response.LoginResponse;
import com.emnuelht.API.Delivery.Models.Request.RegisterValidateRequest;
import com.emnuelht.API.Delivery.Models.Response.RegisterResponse;
import com.emnuelht.API.Delivery.Repository.UsersRepository;
import com.emnuelht.API.Delivery.Services.ModelsConstructService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private UsersRepository usersRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private ModelsConstructService modelsConstructService;
    @Value("${aes.secret}")
    private String secretKey;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
            );

            CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
            UsersEntity user = userDetails.getUsersEntity();

            String accessToken = jwtUtil.generateToken(user.getId());
            String generateRefreshToken = jwtUtil.generateRefreshToken(user.getId());
            String refreshToken = AESUtil.encrypt(generateRefreshToken, secretKey);

            return ResponseEntity.ok(
                    new LoginResponse(
                            accessToken,
                            refreshToken,
                            modelsConstructService.getUser(user.getId())
                    )
            );
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("E-mail ou senha inválidos!");
        }
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterValidateRequest request, BindingResult result) {
        try {

            if (result.hasErrors()) {
                return ResponseEntity.badRequest().body(result.getAllErrors());
            }

            if (usersRepository.existsByEmail(request.getEmail())) {
                return ResponseEntity.badRequest().body("Email já está em uso");
            }

            if (usersRepository.existsByCpf(request.getCpf())) {
                return ResponseEntity.badRequest().body("CPF já está cadastrado");
            }

            UsersEntity user = new UsersEntity();
            user.setFirstName(request.getFirstName());
            user.setLastName(request.getLastName());
            user.setEmail(request.getEmail());
            user.setCpf(request.getCpf());
            user.setPassword(passwordEncoder.encode(request.getPassword()));

            usersRepository.save(user);

            String accessToken = jwtUtil.generateToken(user.getId());
            String generateRefreshToken = jwtUtil.generateRefreshToken(user.getId());
            String refreshToken = AESUtil.encrypt(generateRefreshToken, secretKey);

            return ResponseEntity.ok(new RegisterResponse(
                    accessToken,
                    refreshToken,
                    modelsConstructService.getUser(user.getEmail())
            ));
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Ocorreu algum erro ao se cadastrar!");
        }
    }

    @PostMapping("/refresh")
    public ResponseEntity<?> refreshToken(@RequestBody RefreshTokenRequest request) {
        try {
            String refreshToken = AESUtil.decrypt(request.getRefreshToken(), secretKey);

            // Verifica se o refresh token é válido
            if (jwtUtil.isRefreshTokenExpired(refreshToken)) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Refresh token expirado");
            }

            String userId = jwtUtil.extractId(refreshToken);
            if (userId == null || !jwtUtil.isRefreshTokenValid(refreshToken, userId)) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Refresh token inválido");
            }

            // Gera um novo access token
            String newAccessToken = jwtUtil.generateToken(userId);
            return ResponseEntity.ok(new LoginResponse(newAccessToken, refreshToken, null));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Erro ao processar o refresh token");
        }
    }

    @PostMapping("/check-auth")
    public ResponseEntity<?> checkAuth() {
        try {
//            String refreshToken = request.getRefreshToken();
//
//            if (jwtUtil.isRefreshTokenExpired(refreshToken)) {
//                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Refresh token expirado");
//            }
//
//            String userId = jwtUtil.extractId(refreshToken);
//            if (userId == null || !jwtUtil.isRefreshTokenValid(refreshToken, userId)) {
//                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Refresh token inválido");
//            }

            return ResponseEntity.ok("Usuário ainda está logado");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Erro ao verificar autenticação");
        }
    }
}
