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

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import project.nexux.DTO.UsersDTO;
import project.nexux.security.jwt.JwtUtil;
import project.nexux.service.UsersService;

@RestController
@RequestMapping("/home")
public class HomeController {
	
	@Autowired
	HttpServletResponse serveletResponse;
	
	@Autowired
	PasswordEncoder passwordEncoder;

	@Autowired
	UsersService usersService;
	
	@Autowired
	AuthenticationManager authenticationManager;
	
	@Autowired
	JwtUtil jwtUtil;
	
//	@PostMapping("/home")
//	public ModelAndView home() {
//		
//	}
	
	@PostMapping("/register")
	public String registerUser(@RequestParam("username") String userName, @RequestParam("password")String password, @RequestParam("name")String name, @RequestParam("email")String email)
	{
		UsersDTO usersDTO = new UsersDTO();
		String encodedPassword = passwordEncoder.encode(password);
		usersDTO.setUsername(userName);
		usersDTO.setName(name);
		usersDTO.setEmail(email);
		usersDTO.setPassword(encodedPassword);
		usersService.registerUser(usersDTO);
		return "success";
	}
	
	@PostMapping("/login")
	public String token(@RequestParam("username")String userName, @RequestParam("password") String passWord){
		Authentication authentication =
				authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(userName, passWord));
		if(authentication.isAuthenticated()) {
			Cookie cookie = new Cookie("JwtToken", jwtUtil.generateToken(userName));
			cookie.setSecure(true);
			cookie.setHttpOnly(true);
			cookie.setMaxAge(200);
			cookie.setPath("/");
			serveletResponse.addCookie(cookie);
			return "Success";
		}else {
			return null;
		}
	}
	
}
