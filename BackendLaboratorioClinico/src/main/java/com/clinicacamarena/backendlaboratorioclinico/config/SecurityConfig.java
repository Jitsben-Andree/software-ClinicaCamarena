package com.clinicacamarena.backendlaboratorioclinico.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;


@Configuration
public class SecurityConfig {
    //encriptamos la contraseña para guardar en la db
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    //para probar en postman, equipo tenemos q quitar esto cuando empecemos con el frontend
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                // desactivamos CSRF esto no es necesario apra la api rest con angular
                .csrf(AbstractHttpConfigurer::disable)

                // configuramos que rutas son públicas y cuales seran privadas
                .authorizeHttpRequests(auth -> auth
                        //  hacemos publico el endpoint de registro para probar con postman
                        .requestMatchers("/api/pacientes/registrar").permitAll()

                        // cualquier otra peticion al servidor requerirá autenticacion , solooo para pruebassss
                        .anyRequest().authenticated()
                );

        return http.build();
    }
}
