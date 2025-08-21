package phucngo.personal.jwt;

import com.nimbusds.jose.JWSAlgorithm;
import com.nimbusds.jose.JWSHeader;
import com.nimbusds.jose.crypto.RSASSASigner;
import com.nimbusds.jose.jwk.JWK;
import com.nimbusds.jose.jwk.JWKSet;
import com.nimbusds.jose.jwk.RSAKey;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;
import phucngo.personal.config.JwtKeyLoader;
import phucngo.personal.config.JwtProperties;

import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.time.Instant;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@Service
public class JwtServiceImpl implements JwtService {
    private final JwtProperties jwtProperties;
    private final RSAKey rsaJwk;
    private final JWKSet publicJwkSet;

    @Autowired
    public JwtServiceImpl(JwtProperties jwtProperties) throws Exception {
        this.jwtProperties = jwtProperties;

        RSAPrivateKey privateKey = JwtKeyLoader.readPrivateKey(jwtProperties.getPrivatePemPath());
        RSAPublicKey publicKey = JwtKeyLoader.readPublicKey(jwtProperties.getPublicPemPath());

        this.rsaJwk = new RSAKey.Builder(publicKey).privateKey(privateKey).keyID(jwtProperties.getKeyId()).build();
        this.publicJwkSet = new JWKSet(rsaJwk.toPublicJWK());
    }

    @Override
    public String generateAccessToken(String userId, String email, String roleName) {
        var now = Instant.now();
        var payloads = new JWTClaimsSet.Builder()
                .issuer(jwtProperties.getIssuer())
                .subject(userId)
                .claim("email", email)
                .claim("role", roleName)
                .issueTime(Date.from(now))
                .expirationTime(Date.from(now.plusSeconds(jwtProperties.getAccessTtlMin() * 60L)))
                .jwtID(UUID.randomUUID().toString())
                .build();
        return sign(payloads);
    }

    @Override
    public String generateRefreshToken(String userId, String email, String prevJti) {
        var now = Instant.now();
        var payloads = new JWTClaimsSet.Builder()
                .issuer(jwtProperties.getIssuer())
                .subject(userId)
                .claim("email", email)
                .claim("type", "refresh")
                .claim("prev_jti", prevJti) // gợi ý lưu chuỗi rotation
                .issueTime(Date.from(now))
                .expirationTime(Date.from(now.plusSeconds(jwtProperties.getRefreshTtlDay() * 86400L)))
                .jwtID(UUID.randomUUID().toString())
                .build();
        return sign(payloads);
    }


    private String sign(JWTClaimsSet payloads){
        try{
            var header = new JWSHeader.Builder(JWSAlgorithm.RS256).keyID(rsaJwk.getKeyID()).build();
            var jwt = new SignedJWT(header, payloads);
            jwt.sign(new RSASSASigner(rsaJwk.toPrivateKey()));

            return jwt.serialize();
        }catch (Exception e) {
            throw new IllegalStateException("Cannot sign JWT", e);
        }
    }

    @Override
    @Bean
    public JWKSet publicJwkSet() {
        return this.publicJwkSet;
    }

}
