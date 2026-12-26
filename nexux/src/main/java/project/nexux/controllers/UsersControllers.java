package project.nexux.controllers;

import java.util.Iterator;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.token.Token;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import project.nexux.DTO.UsersDTO;
import project.nexux.security.jwt.JwtUtil;
import project.nexux.service.UsersService;

@RestController
@RequestMapping("/user")
public class UsersControllers {
	
	@Autowired
	PasswordEncoder passwordEncoder;

	@Autowired
	UsersService usersService;
	
	@Autowired
	AuthenticationManager authenticationManager;
	
	@Autowired
	JwtUtil jwtUtil;
	
	@RequestMapping("/isUserExists")
	public boolean authenticateUser(@RequestParam("username")String userName,@RequestParam("password")String passWord) {
		return usersService.isUserExists(userName, passWord);
	}
	
	
	
	@GetMapping("/getAllUsers")
	public Iterator<UsersDTO> getAllUsers(){
		return usersService.getListOfUsers();
	}
	
}
