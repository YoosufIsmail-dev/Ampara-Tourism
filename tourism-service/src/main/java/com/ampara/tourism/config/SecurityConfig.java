package com.ampara.tourism.config;

import com.ampara.tourism.security.AppUserDetailsService;
import com.ampara.tourism.security.JwtAuthFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final JwtAuthFilter jwtAuthFilter;
    private final AppUserDetailsService userDetailsService;
    private final RateLimitFilter rateLimitFilter;

    public SecurityConfig(
            JwtAuthFilter jwtAuthFilter,
            AppUserDetailsService userDetailsService,
            RateLimitFilter rateLimitFilter) {

        this.jwtAuthFilter = jwtAuthFilter;
        this.userDetailsService = userDetailsService;
        this.rateLimitFilter = rateLimitFilter;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public DaoAuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider provider =
                new DaoAuthenticationProvider();

        provider.setUserDetailsService(userDetailsService);
        provider.setPasswordEncoder(passwordEncoder());

        return provider;
    }

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration config) throws Exception {

        return config.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http)
            throws Exception {

        http

                // CSRF disabled because this is a stateless JWT API
                .csrf(csrf -> csrf.disable())

                // Enable CORS
                .cors(cors -> {})

                // JWT authentication = stateless
                .sessionManagement(sm ->
                        sm.sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS))

                .authorizeHttpRequests(auth -> auth

                        // =================================================
                        // PUBLIC API
                        // =================================================

                        .requestMatchers("/api/auth/**")
                        .permitAll()

                        .requestMatchers(
                                "/swagger-ui/**",
                                "/v3/api-docs/**")
                        .permitAll()

                        .requestMatchers("/actuator/health")
                        .permitAll()

                        .requestMatchers("/h2-console/**")
                        .permitAll()

                        // Public GET APIs
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/attractions/**",
                                "/api/hotels/**")
                        .permitAll()

                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/places/**")
                        .permitAll()

                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/rooms/**",
                                "/api/foods/**")
                        .permitAll()
                        
                        // ✅ இங்கே தான் புதிய Facilities API-க்கு அனுமதி சேர்க்கப்பட்டுள்ளது
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/facilities/**")
                        .permitAll()

                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/food-orders")
                        .permitAll()

                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/reviews/**")
                        .permitAll()

                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/weather/**")
                        .permitAll()

                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/live/**")
                        .permitAll()

                        .requestMatchers("/api/ai/**")
                        .permitAll()

                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/config/**")
                        .permitAll()

                        // =================================================
                        // PUBLIC FRONTEND / STATIC FILES
                        // =================================================

                        .requestMatchers(
                           "/",
                           "/index.html",
                           "/map.html",
                           "/map.js",
                           "/map.css",
                           "/town.html",
                           "/events.html",
                           "/auth.html",
                           "/analytics.html",
                           "/favicon.ico",
                           "/error",
                           "/css/**",
                           "/js/**",
                           "/assets/**",
                           "/images/**",
                           "/fonts/**",
                           "/static/**"     
                        )
                        .permitAll()

                        // =================================================
                        // PUBLIC FEATURES
                        // =================================================

                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/emergency-contacts/**")
                        .permitAll()

                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/transport/**")
                        .permitAll()

                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/nearby-facilities/**")
                        .permitAll()

                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/events/**")
                        .permitAll()

                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/gallery/**")
                        .permitAll()

                        .requestMatchers("/api/i18n/**")
                        .permitAll()

                        .requestMatchers("/api/voice-guide/**")
                        .permitAll()

                        .requestMatchers("/api/offline/**")
                        .permitAll()

                        // Analytics view tracking is public
                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/analytics/view")
                        .permitAll()

                        // Push registration/status is public
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/push/status")
                        .permitAll()

                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/push/register",
                                "/api/push/unregister")
                        .permitAll()

                        // =================================================
                        // ADMIN ONLY
                        // =================================================

                        .requestMatchers("/api/admin/**")
                        .hasRole("ADMIN")

                        .requestMatchers(
                                "/api/analytics/dashboard",
                                "/api/analytics/place/**")
                        .hasRole("ADMIN")

                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/push/send")
                        .hasRole("ADMIN")

                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/attractions/**",
                                "/api/hotels/**",
                                "/api/places/**")
                        .hasRole("ADMIN")

                        .requestMatchers(
                                HttpMethod.PUT,
                                "/api/attractions/**",
                                "/api/hotels/**",
                                "/api/places/**")
                        .hasRole("ADMIN")

                        .requestMatchers(
                                HttpMethod.DELETE,
                                "/api/attractions/**",
                                "/api/hotels/**",
                                "/api/places/**")
                        .hasRole("ADMIN")

                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/emergency-contacts/**",
                                "/api/transport/**",
                                "/api/nearby-facilities/**",
                                "/api/events/**",
                                "/api/gallery/**")
                        .hasRole("ADMIN")

                        .requestMatchers(
                                HttpMethod.PUT,
                                "/api/emergency-contacts/**",
                                "/api/transport/**",
                                "/api/nearby-facilities/**",
                                "/api/events/**",
                                "/api/gallery/**")
                        .hasRole("ADMIN")

                        .requestMatchers(
                                HttpMethod.DELETE,
                                "/api/emergency-contacts/**",
                                "/api/transport/**",
                                "/api/nearby-facilities/**",
                                "/api/events/**",
                                "/api/gallery/**")
                        .hasRole("ADMIN")

                        // =================================================
                        // EVERYTHING ELSE
                        // =================================================

                        .anyRequest()
                        .authenticated()
                )

                // H2 Console requires frames from same origin
                .headers(headers ->
                        headers.frameOptions(
                                frame -> frame.sameOrigin()))

                // Rate limiting
                .addFilterBefore(
                        rateLimitFilter,
                        UsernamePasswordAuthenticationFilter.class)

                // JWT authentication
                .addFilterBefore(
                        jwtAuthFilter,
                        UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}