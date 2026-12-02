package cl.duoc.nutrivida.config;

import cl.duoc.nutrivida.security.JwtAuthenticationFilter;
import cl.duoc.nutrivida.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtService jwtService;
    private final UserDetailsService userDetailsService;

    @Bean
    public JwtAuthenticationFilter jwtAuthenticationFilter() {
        return new JwtAuthenticationFilter(jwtService, userDetailsService);
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(AbstractHttpConfigurer::disable)
            .cors(cors -> cors.configure(http))
            .authorizeHttpRequests(auth -> auth
                .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()

                .requestMatchers("/api/auth/**").permitAll()
                .requestMatchers("/api/servicios/**").permitAll()
                .requestMatchers("/swagger-ui.html", "/swagger-ui/**", "/v3/api-docs/**", "/webjars/**").permitAll()
                .requestMatchers("/error").permitAll()

                .requestMatchers("/api/usuarios/**").hasRole("Administrador")

                .requestMatchers("/api/citas/**").hasAnyRole("Paciente", "Nutricionista", "Administrador")
                .requestMatchers("/api/nutricionistas/**").hasAnyRole("Paciente", "Nutricionista", "Administrador")

                .requestMatchers("/api/pacientes/me").hasAnyRole("Paciente", "Nutricionista", "Administrador")
                .requestMatchers("/api/pacientes/**").hasAnyRole("Nutricionista", "Administrador")

                .requestMatchers(HttpMethod.GET, "/api/tratamientos/mis-planes").hasAnyRole("Paciente", "Nutricionista", "Administrador")
                .requestMatchers(HttpMethod.PUT, "/api/tratamientos/*/hidratacion").hasAnyRole("Paciente", "Nutricionista", "Administrador")
                .requestMatchers(HttpMethod.GET, "/api/tratamientos/**").hasAnyRole("Nutricionista", "Administrador")
                .requestMatchers(HttpMethod.POST, "/api/tratamientos/**").hasAnyRole("Nutricionista", "Administrador")
                .requestMatchers(HttpMethod.PUT, "/api/tratamientos/**").hasAnyRole("Nutricionista", "Administrador")
                .requestMatchers(HttpMethod.DELETE, "/api/tratamientos/**").hasAnyRole("Nutricionista", "Administrador")

                .requestMatchers(HttpMethod.GET, "/api/progreso/mi-progreso").hasAnyRole("Paciente", "Nutricionista", "Administrador")
                .requestMatchers(HttpMethod.GET, "/api/progreso/paciente/**").hasAnyRole("Nutricionista", "Administrador")
                .requestMatchers(HttpMethod.POST, "/api/progreso/**").hasAnyRole("Paciente", "Nutricionista", "Administrador")
                .requestMatchers(HttpMethod.PUT, "/api/progreso/**").hasAnyRole("Nutricionista", "Administrador")
                .requestMatchers(HttpMethod.DELETE, "/api/progreso/**").hasAnyRole("Paciente", "Nutricionista", "Administrador")

                .anyRequest().authenticated()
            )
            .sessionManagement(session -> session
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            )
            .authenticationProvider(authenticationProvider())
            .addFilterBefore(jwtAuthenticationFilter(), UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider(userDetailsService);
        authProvider.setPasswordEncoder(passwordEncoder());
        return authProvider;
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}