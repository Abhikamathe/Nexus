package project.nexux.config;

import org.springframework.context.annotation.Bean;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import project.nexux.service.JwtService;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.csrf.CookieCsrfTokenRepository;
import org.springframework.security.web.csrf.CsrfTokenRequestAttributeHandler;

import project.nexux.security.JwtAuthenticationFilter;
import project.nexux.service.AuthenticateService;
import project.nexux.service.JwtUserDetailsService;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import java.util.List;

@org.springframework.context.annotation.Configuration
public class Configuration {
	 @Bean
	    public PasswordEncoder encoder() {
	        return new BCryptPasswordEncoder();
	    }

	    @Bean
	    public UserDetailsService userDetailsService(
	            JwtUserDetailsService jwtUserDetailsService) {
	        return jwtUserDetailsService;
	    }

	    @Bean
	    public DaoAuthenticationProvider daoAuthenticationProvider(
	            UserDetailsService userDetailsService,
	            PasswordEncoder encoder) {

	        DaoAuthenticationProvider authProvider =
	                new DaoAuthenticationProvider(userDetailsService);

	        authProvider.setPasswordEncoder(encoder);

	        return authProvider;
	    }

	    @Bean
	    public AuthenticationManager authenticationManager(
	            AuthenticationConfiguration configuration) throws Exception {
	        return configuration.getAuthenticationManager();
	    }
	    
	    @Bean
	    public JwtAuthenticationFilter jwtAuthenticationFilter(
	            JwtService jwtService,
	            UserDetailsService userDetailsService) {

	        return new JwtAuthenticationFilter(
	                jwtService,
	                userDetailsService);
	    }
	    @Bean
	    public CorsConfigurationSource corsConfigurationSource() {

	        CorsConfiguration configuration = new CorsConfiguration();

	        configuration.setAllowedOrigins(
	            List.of("http://localhost:5173")
	        );

	        configuration.setAllowedMethods(
	            List.of("GET", "POST", "PUT", "DELETE", "OPTIONS")
	        );

	        configuration.setAllowedHeaders(
	            List.of("*")
	        );

	        configuration.setAllowCredentials(true);

	        UrlBasedCorsConfigurationSource source =
	            new UrlBasedCorsConfigurationSource();

	        source.registerCorsConfiguration("/**", configuration);

	        return source;
	    }

@Bean
public SecurityFilterChain securityFilterChain(
        HttpSecurity http,
        JwtAuthenticationFilter jwtAuthenticationFilter,
        DaoAuthenticationProvider daoAuthenticationProvider)
        throws Exception {

    CookieCsrfTokenRepository csrfRepository =
            CookieCsrfTokenRepository.withHttpOnlyFalse();

    csrfRepository.setHeaderName("X-CSRF-TOKEN");

    http
    
    .cors(Customizer.withDefaults())

    .csrf(csrf -> csrf
            .csrfTokenRepository(csrfRepository)
            .csrfTokenRequestHandler(
                new CsrfTokenRequestAttributeHandler()
            )
        )
        .authenticationProvider(daoAuthenticationProvider)
        .sessionManagement(session ->
            session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
        )
        .authorizeHttpRequests(auth -> auth
            .requestMatchers("/user/**", "/api/auth/**").permitAll()
            .anyRequest().authenticated()
        )
        .addFilterBefore(
            jwtAuthenticationFilter,
            UsernamePasswordAuthenticationFilter.class
        );

    return http.build();
}

}
