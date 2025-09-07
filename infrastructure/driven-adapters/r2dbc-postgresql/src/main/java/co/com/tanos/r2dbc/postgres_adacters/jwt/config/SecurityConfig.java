package co.com.tanos.r2dbc.postgres_adacters.jwt.config;

import co.com.tanos.r2dbc.postgres_adacters.jwt.adapter.JwtAuthenticationManager;
import co.com.tanos.r2dbc.postgres_adacters.jwt.adapter.JwtSecurityContextRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;

@Configuration
@EnableWebFluxSecurity
public class SecurityConfig {
    private final JwtAuthenticationManager authenticationManager;
    private final JwtSecurityContextRepository securityContextRepository;

    public SecurityConfig(JwtAuthenticationManager authenticationManager,
                          JwtSecurityContextRepository securityContextRepository) {
        this.authenticationManager = authenticationManager;
        this.securityContextRepository = securityContextRepository;
    }

    @Bean
    public SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity http) {
        return http
                .csrf(ServerHttpSecurity.CsrfSpec::disable)
                .authenticationManager(authenticationManager) // tu manager
                .securityContextRepository(securityContextRepository) // tu repo, no el default
                .authorizeExchange(exchanges -> exchanges
                        .pathMatchers("/api/v1/pendientes").hasRole("ADMIN")
                        .anyExchange().authenticated()
                )
                .build();
    }
}
