package es.udemy.flormancha.security;

import es.udemy.flormancha.security.filter.JwtAuthenticationFilter;
import es.udemy.flormancha.security.filter.JwtValidationFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

import java.util.Arrays;

// Con la notacion Configuration le decimos a Spring que esta clase es de configuracion
@Configuration
public class SpringSecurityConfig {

    @Autowired
    private AuthenticationConfiguration authenticationConfiguration;

    @Bean
    AuthenticationManager authenticationManager() {
        try {
            return authenticationConfiguration.getAuthenticationManager();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // Resto de configuraciones de seguridad...

    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        return http
                .authorizeHttpRequests(authz -> authz
                        // Todas las rutas de usuarios, menos /register
                        .requestMatchers("/flormancha/usuarios/**").authenticated()
                        .requestMatchers(HttpMethod.POST, "/flormancha/usuarios/register").hasRole("ADMIN")

                        // Todas las rutas de eventos
                        .requestMatchers("/flormancha/eventos/**").authenticated()
                        .requestMatchers(HttpMethod.POST, "/flormancha/eventos/nuevo").hasRole("ADMIN")

                        // Asistencias
                        .requestMatchers("/flormancha/asistencias/**").authenticated()

                        // Swagger público
                        .requestMatchers("/v3/api-docs/**", "/swagger-ui/**", "/swagger-ui.html").permitAll()

                        .anyRequest().authenticated()
                )
                .addFilter(new JwtAuthenticationFilter(authenticationManager()))
                .addFilter(new JwtValidationFilter(authenticationManager()))
                .csrf(csrf -> csrf.disable())
                .cors(cors -> cors.configurationSource(corsConfigurationSource()))
                .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .build();
    }

    //CORS para la comunicacion entre api y flutter web?
    //Vamos a usar un emulador android por lo que es posible que este CORS no intervenga.
    @Bean
    CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowedOriginPatterns(Arrays.asList("*")); // Recibe una lista de rutas permitidas. De momento la generica.
        config.setAllowedMethods(Arrays.asList("GET", "POST", "DELETE", "PUT")); // Tipos de metodos
        config.setAllowedHeaders(Arrays.asList("Authorization", "Content-Type")); // Authorization para enviar los tokens, y Content-Type para enviar JSON
        config.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);

        return source;
    }

    //Filtro de Spring se ejecute siempre
    @Bean
    FilterRegistrationBean<CorsFilter> corsFilter() {
        FilterRegistrationBean<CorsFilter> corsBean = new FilterRegistrationBean<>(new CorsFilter(corsConfigurationSource()));
        corsBean.setOrder(Ordered.HIGHEST_PRECEDENCE);
        return corsBean;
    }


    /*************NOTAS****************
     *
     *
    requestMatchers(HttpMethod.GET, "/flormancha/perfil").authenticated()
    authenticated() significa que cualquier usuario que haya hecho login puede acceder, sin necesidad de un rol específico.

    Si quisieras un rol concreto, usarías .hasRole("ROL") o .hasAuthority("ROL").
     */

}
