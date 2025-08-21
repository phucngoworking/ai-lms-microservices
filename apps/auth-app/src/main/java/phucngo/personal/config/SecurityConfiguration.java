package phucngo.personal.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import phucngo.personal.security.RestAccessDeniedHandler;
import phucngo.personal.security.RestAuthenticationEntryPoint;
import phucngo.personal.security.SecurityExceptionAutoConfiguration;

    /*
    private final AuthenticationEntryPoint authenticationEntryPoint;
    private final AccessDeniedHandler accessDeniedHandler;

    @Autowired
    public SecurityConfiguration(
            ObjectProvider<AuthenticationEntryPoint> entryPointProvider,
            ObjectProvider<AccessDeniedHandler> deniedProvider
    ) {
        // fallback phòng TH auto-config chưa nạp được
        this.authenticationEntryPoint = entryPointProvider.getIfAvailable(RestAuthenticationEntryPoint::new);
        this.accessDeniedHandler = deniedProvider.getIfAvailable(RestAccessDeniedHandler::new);
    }
    * */

@Configuration
@EnableWebSecurity
public class SecurityConfiguration {

    private final RestAuthenticationEntryPoint restAuthenticationEntryPoint;
    private final RestAccessDeniedHandler restAccessDeniedHandler;

    @Autowired
    public SecurityConfiguration(RestAuthenticationEntryPoint auth, RestAccessDeniedHandler denied) {
        this.restAuthenticationEntryPoint = auth;
        this.restAccessDeniedHandler = denied;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain security(HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                    .requestMatchers("/auth/**", "/.well-known/jwks.json", "/actuator/health",
                            "/v3/api-docs/**", "/swagger-ui/**").permitAll()
                    .anyRequest().authenticated())
                .exceptionHandling(exHandling -> exHandling
                    .authenticationEntryPoint(restAuthenticationEntryPoint)// 401 ngoài luồng JWT
                    .accessDeniedHandler(restAccessDeniedHandler)
                );

        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
        return authConfig.getAuthenticationManager();
    }
}
