package project.nexux.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import project.nexux.security.jwt.JwtUtil;
import project.nexux.service.UsersService;

@RestController
@RequestMapping("/login")
public class HomeController {
	
	@Autowired
	PasswordEncoder passwordEncoder;

	@Autowired
	UsersService usersService;
	
	@Autowired
	AuthenticationManager authenticationManager;
	
	@Autowired
	JwtUtil jwtUtil;
	
	@PostMapping("/getToken")
	public String token(@RequestParam("username")String userName, @RequestParam("password") String passWord){
		Authentication authentication =
				authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(userName, passWord));
		if(authentication.isAuthenticated()) {
			return jwtUtil.generateToken(userName);
		}else {
			return null;
		}
	}
	
}
