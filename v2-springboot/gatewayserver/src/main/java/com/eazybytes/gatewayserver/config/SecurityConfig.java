package com.eazybytes.gatewayserver.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.convert.converter.Converter;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.ReactiveJwtAuthenticationConverterAdapter;
import org.springframework.security.web.server.SecurityWebFilterChain;
import org.springframework.web.reactive.config.EnableWebFlux;
import reactor.core.publisher.Mono;

@Configuration
@EnableWebFluxSecurity
// @EnableWebSecurity enables Spring Security’s web security support and
// provides the Spring MVC integration.
public class SecurityConfig {
        @Bean
        public SecurityWebFilterChain springWebSecurityFilterChain(ServerHttpSecurity serverHttpSecurity) {
                serverHttpSecurity.authorizeExchange(exchanges -> exchanges
                                .pathMatchers(HttpMethod.GET).permitAll()
                                .pathMatchers("/eazybank/accounts/**").hasRole("ACCOUNTS")
                                .pathMatchers("/eazybank/loans/**").authenticated()
                                .pathMatchers("/eazybank/cards/**").authenticated())
                                .oauth2ResourceServer(oAuth2ResourceServerSpec -> oAuth2ResourceServerSpec
                                                .jwt(jwtSpec -> jwtSpec.jwtAuthenticationConverter(
                                                                grantedAuthoritiesExtractor())));
                serverHttpSecurity
                                .csrf(csrfSpec -> csrfSpec.disable());

                return serverHttpSecurity.build();
        }

        private Converter<Jwt, Mono<AbstractAuthenticationToken>> grantedAuthoritiesExtractor() {
                JwtAuthenticationConverter jwtAuthenticationConverter = new JwtAuthenticationConverter();
                jwtAuthenticationConverter.setJwtGrantedAuthoritiesConverter(new KeycloakRoleConverter());
                return new ReactiveJwtAuthenticationConverterAdapter(jwtAuthenticationConverter);
        }
}
