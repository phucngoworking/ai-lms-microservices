package phucngo.personal.jwt;

import com.nimbusds.jose.jwk.JWKSet;

import java.util.List;

public interface JwtService {
    String generateAccessToken(String userId, String email, String roleName);
    String generateRefreshToken(String userId, String email, String prevJti);
    JWKSet publicJwkSet();
}
