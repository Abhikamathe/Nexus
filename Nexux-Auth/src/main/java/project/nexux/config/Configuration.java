package project.nexux.config;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import jakarta.servlet.DispatcherType;
import project.nexux.security.InternalAuthenticationFilter;
import project.nexux.security.jwt.JwtAuthenticationFilter;
import project.nexux.security.jwt.JwtUtil;
import project.nexux.service.AuthenticateService;

@org.springframework.context.annotation.Configuration
public class Configuration {
	
	@Bean
	public PasswordEncoder encoder() {
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	public UserDetailsService userDetailsService() {
		return new AuthenticateService();
	}
	
	
	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration config) {
		return config.getAuthenticationManager();
	}
	
	@Bean
	public DaoAuthenticationProvider daoAuthenticationProvider() {
		DaoAuthenticationProvider authProvider= new DaoAuthenticationProvider(userDetailsService());
		authProvider.setPasswordEncoder(encoder());
		return authProvider;
	}
	
	@Bean
	public JwtUtil jwtUtil() {
		return new JwtUtil();
	}
	
	@Bean
	public CorsConfigurationSource corsConfigurationSource() {

	    CorsConfiguration config = new CorsConfiguration();

	    config.setAllowedOrigins(List.of("http://localhost:5173"));

	    config.setAllowedMethods(List.of(
	        "GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS"
	    ));

	    config.setAllowedHeaders(List.of("*"));
	    config.setAllowCredentials(true);
	    config.setMaxAge(3600L);

	    UrlBasedCorsConfigurationSource source =
	        new UrlBasedCorsConfigurationSource();

	    source.registerCorsConfiguration("/**", config);

	    return source;
	}
	
	@Bean
	public InternalAuthenticationFilter InternalAuthenticationFilter() {
		// TODO Auto-generated method stub
		return new InternalAuthenticationFilter();
	}
	
	@Bean
	public JwtAuthenticationFilter jwtAuthenticationFilter() {
		return new JwtAuthenticationFilter();
	}
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) {
		http
		.csrf(csrf -> csrf.disable())
		.authorizeHttpRequests(auth->
		auth.dispatcherTypeMatchers(DispatcherType.ERROR).permitAll()
			.requestMatchers("/user/**").hasRole("USER")
			.requestMatchers("/home/**").permitAll()
			.anyRequest().authenticated()
		)
		.sessionManagement(sm->
		sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
		.httpBasic(Customizer.withDefaults());
		http.authenticationProvider(daoAuthenticationProvider());
		
		
		InternalAuthenticationFilter internalAuthenticationFilter=
				InternalAuthenticationFilter();
				
		JwtAuthenticationFilter jwtfilter = 
				jwtAuthenticationFilter();
		
		
		http.addFilterBefore(jwtfilter, UsernamePasswordAuthenticationFilter.class);
		http.addFilterBefore(internalAuthenticationFilter, JwtAuthenticationFilter.class);

		
		http.cors(cors ->
	    cors.configurationSource(corsConfigurationSource()));
		return http.build();
	}

}
