package com.library.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .cors().and().csrf().disable() // CORS diurus oleh WebConfig. CSRF dimatikan untuk API.
            .sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS) // REST API sifatnya tanpa sesion (Stateless)
            .and()
            .authorizeHttpRequests()
                // Bebaskan Rute Publik
                .antMatchers("/api/public/**").permitAll()
                // Rute Sync dan Internal Wajib Otorisasi (Butuh Validasi Firebase UID)
                .antMatchers("/api/auth/**").authenticated()
                .antMatchers("/api/buku/**").authenticated()
                .antMatchers("/api/transaksi/**").authenticated()
                .anyRequest().permitAll()
            .and()
            // Pasang Penjaga Pintu Masuk kita tepat sebelum filter bawaan Spring
            .addFilterBefore(new FirebaseTokenFilter(), UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}
