package phucngo.personal.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import phucngo.personal.jwt.JwtService;
import phucngo.personal.token.RefreshToken;
import phucngo.personal.token.RefreshTokenRepository;
import phucngo.personal.user.User;
import phucngo.personal.user.UserRepository;

import java.time.Instant;

@RestController
@RequestMapping("/auth")
public class AuthController {
    record LoginRequest(String email, String password){}
    record TokenPair(String accessToken, String refreshToken, long expiresInSec) {}
    record RefreshRequest(String refreshToken) {}

    private final UserRepository userRepository;
    private final RefreshTokenRepository refreshTokenRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    private final AuthenticationManager authenticationManager;

    @Autowired
    public AuthController(UserRepository userRepository, RefreshTokenRepository refreshTokenRepository, PasswordEncoder passwordEncoder, JwtService jwtService, AuthenticationManager authenticationManager) {
        this.userRepository = userRepository;
        this.refreshTokenRepository = refreshTokenRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request, @RequestHeader(value = "User-Agent", required = false) String userAgent, @RequestHeader(value = "X-Forwarded-For", required = false) String ip) {
        var user = userRepository.findByEmail(request.email()).orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Invalid user email"));

        if (!passwordEncoder.matches(request.password(), user.getPasswordHash())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Invalid user password");
        }

//         var auth =  authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.email(), request.password()));
//         var principal = auth.getPrincipal();

        var accessToken = jwtService.generateAccessToken(user.getId(), user.getEmail(), user.getRole().name());
        var refreshToken = jwtService.generateRefreshToken(user.getId(), user.getEmail(), null);

        // Create new and save refresh token into DB
        var jti = parseJti(refreshToken);
        var refreshTokenObject = new RefreshToken();
        refreshTokenObject.setJti(jti);
        refreshTokenObject.setUserId(user.getId());
        refreshTokenObject.setExpiresAt(Instant.now().plusSeconds(7 * 86400)); // sync với props
        refreshTokenObject.setRevoked(false);
        refreshTokenObject.setUserAgent(userAgent);
        refreshTokenObject.setIp(ip);

        this.refreshTokenRepository.save(refreshTokenObject);

        return ResponseEntity.ok(new TokenPair(accessToken, refreshToken, 15 * 60));
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(@RequestBody RefreshRequest request) {
        var jti = parseJti(request.refreshToken());
        var oldToken = refreshTokenRepository.findByJti(jti).orElseThrow(() -> new BadCredentialsException("Invalid refresh token"));

        if (oldToken.isRevoked() || oldToken.getExpiresAt().isBefore(Instant.now())) {
            return ResponseEntity.ok().build();
        }

        oldToken.setRevoked(true);
        refreshTokenRepository.save(oldToken);

        return ResponseEntity.ok().build();
    }

    @PostMapping("/refresh")
    public ResponseEntity<?> refreshToken(@RequestBody RefreshRequest request){
        var jti = parseJti(request.refreshToken());
        var oldToken = refreshTokenRepository.findByJti(jti).orElseThrow(() -> new BadCredentialsException("Invalid refresh token"));

        if (oldToken.isRevoked() || oldToken.getExpiresAt().isBefore(Instant.now())) {
            throw new BadCredentialsException("Refresh token is revoked or expired");
        }

        var user = userRepository.findById(oldToken.getUserId()).orElseThrow();

        var accessToken = jwtService.generateAccessToken(user.getId(), user.getEmail(), user.getRole().name());
        var refreshToken = jwtService.generateRefreshToken(user.getId(), user.getEmail(), null);

        return ResponseEntity.ok(new TokenPair(accessToken, refreshToken, 15 * 60));
    }


    private String parseJti(String jwtStr) {
        try {
            String[] parts = jwtStr.split("\\.");
            if (parts.length != 3) throw new IllegalArgumentException("Not a JWT");
            // nhẹ: dùng Nimbus JWTParser nếu muốn chắc chắn; ở đây giản lược
            // nhưng để chuẩn bạn có thể chuyển sang SignedJWT.parse(jwtStr).getJWTClaimsSet().getJWTID()
            com.nimbusds.jwt.SignedJWT parsed = com.nimbusds.jwt.SignedJWT.parse(jwtStr);
            return parsed.getJWTClaimsSet().getJWTID();
        } catch (Exception e) {
            throw new BadCredentialsException("Invalid token");
        }
    }




}
































