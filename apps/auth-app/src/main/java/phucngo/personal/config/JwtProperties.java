package phucngo.personal.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "auth.jwt")
@Getter
@Setter
public class JwtProperties {
    private String issuer;
    private int accessTtlMin;
    private int refreshTtlDay;
    private String keyId;
    private String privatePemPath;
    private String publicPemPath;
}
