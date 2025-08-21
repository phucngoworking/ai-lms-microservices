package phucngo.personal.security;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;

/** Cấp sẵn 2 bean; service có thể override nếu muốn */
@AutoConfiguration
public class SecurityExceptionAutoConfiguration {//để các service chỉ cần add dependency là có bean sẵn
    @Bean
    @ConditionalOnMissingBean(RestAuthenticationEntryPoint.class)
    public RestAuthenticationEntryPoint restAuthenticationEntryPoint() {
        return new RestAuthenticationEntryPoint();
    }

    @Bean
    @ConditionalOnMissingBean(RestAccessDeniedHandler.class)
    public RestAccessDeniedHandler restAccessDeniedHandler() {
        return new RestAccessDeniedHandler();
    }
}
