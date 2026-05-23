package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    // Injeção do serviço que carrega os dados do utilizador para autenticação
    private final MyUserDetailsService userDetailsService;

    public SecurityConfig(MyUserDetailsService userDetailsService) {
        this.userDetailsService = userDetailsService;
    }

    // Configuração da cadeia de filtros de segurança do Spring Security
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
            .csrf().disable() // Desabilita CSRF (pode ser reabilitado em produção)
            .authorizeHttpRequests(auth -> auth
                // Permite acesso público a estas rotas (sem login)
                .requestMatchers(
                    "/registro.html", "/login.html", "/api/registro",
                    "/css/**", "/js/**", "/images/**"
                ).permitAll()
                // Restringe estas rotas apenas para utilizadores com role ADMIN
                .requestMatchers("/estatisticas.html", "/api/estatisticas/**","/admin.html", "/api/admin/**").hasRole("ADMIN")
                // Todas as outras rotas exigem autenticação
                .anyRequest().authenticated()
            )
            // Configuração da página de login personalizada
            .formLogin(form -> form
                .loginPage("/login.html") // Página de login customizada
                .loginProcessingUrl("/login") // Endpoint para envio do formulário de login
                .defaultSuccessUrl("/index.html", true) // Redirecionamento após login bem-sucedido
                .permitAll()
            )
            // Redireciona para o login após logout
            .logout(logout -> logout.logoutSuccessUrl("/login.html"))
            // Define o serviço de autenticação personalizado
            .userDetailsService(userDetailsService)
            .build();
    }

    // Bean responsável por codificar as senhas com BCrypt
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // Expõe o serviço de carregamento de utilizadores como um bean
    @Bean
    public UserDetailsService userDetailsService() {
        return userDetailsService;
    }
}
