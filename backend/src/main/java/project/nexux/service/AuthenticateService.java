package project.nexux.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import project.nexux.entity.Users;
import project.nexux.repository.UserRepository;
import project.nexux.security.AuthenticateUserDetails;


public class AuthenticateService implements UserDetailsService {

	@Autowired
	UserRepository userRepository;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		return userRepository.findById(username).map(AuthenticateUserDetails::new).orElseThrow();
	}
}
