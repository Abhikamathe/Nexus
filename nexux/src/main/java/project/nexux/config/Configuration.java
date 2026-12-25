package project.nexux.config;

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
	public JwtAuthenticationFilter jwtAuthenticationFilter() {
		return new JwtAuthenticationFilter();
	}
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) {
		http
		.csrf(csrf -> csrf.disable())
		.authorizeHttpRequests(auth->
			auth.requestMatchers("/user/**").authenticated()
			.requestMatchers("/login/**").permitAll()
			.anyRequest().authenticated()
		)
		.sessionManagement(sm->
		sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
		.httpBasic(Customizer.withDefaults());
		http.authenticationProvider(daoAuthenticationProvider());
		
		JwtAuthenticationFilter jwtfilter = 
				jwtAuthenticationFilter();
		http.addFilterBefore(jwtfilter, UsernamePasswordAuthenticationFilter.class);
		return http.build();
	}
}
