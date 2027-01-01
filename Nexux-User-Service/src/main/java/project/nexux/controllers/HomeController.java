package project.nexux.controllers;

import java.net.http.HttpRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import project.nexux.DTO.UsersDTO;
import project.nexux.security.jwt.JwtUtil;
import project.nexux.service.OtpService;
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
	
	@Autowired
	OtpService otpService;
	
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
		usersDTO.setRole("ROLE_USER");
		usersService.registerUser(usersDTO);
		return "success";
	}
	
	@PostMapping("/refresh")
	public void token(HttpServletRequest request) {
		Cookie cookie[] = request.getCookies();
		String userName ;
		String token ;
		try {
			if(cookie==null) {
				serveletResponse.setStatus(403);
				return;
			}
			for(int i=0;i<cookie.length;i++) {
				if("JwtRefreshToken".equals(cookie[i].getName())) {
					token = cookie[i].getValue();
					userName=jwtUtil.extractRefreshUsername(token);
					if(jwtUtil.validateRefreshToken(userName, token)) {
						Cookie responseCookie = new Cookie("JwtToken", jwtUtil.generateToken(userName));
						responseCookie.setSecure(true);
						responseCookie.setHttpOnly(true);
						responseCookie.setMaxAge(300);
						responseCookie.setPath("/");
						serveletResponse.addCookie(responseCookie);
						return;
					}
				}
			}
			serveletResponse.setStatus(403);
		} catch (Exception e) {
			e.printStackTrace();
			return;
		}
	}
	
	@GetMapping("/getotp")
	public String getOtp(@RequestParam("username")String userName) {
		String otp = otpService.generateOtp(userName);
		if(otp!=null) {
			return otp+" OTP WILL BE VALID FOR 5 MINUTES";
		}else {
			return "Failed";
		}
		
		
	}
	
	
	@RequestMapping("/forgotpassword")
	public String forgotPassword(@RequestParam("username")String userName,@RequestParam("otp")String OTP, @RequestParam("newPassword")String newPassword) {
		
		if( usersService.forgotPassword(userName, passwordEncoder.encode(newPassword), OTP)) {
			serveletResponse.addHeader("Set-Cookie", "JwtToken=; Max-Age=0; Path=/; HttpOnly; Secure");
			serveletResponse.addHeader("Set-Cookie", "JwtRefreshToken=; Max-Age=0; Path=/home/refresh; HttpOnly; Secure");
			return "Success Login again";
		}else {
			return "Failed! Check Otp Or Username";
		}
	}
	
	@PostMapping("/login")
	public String token(@RequestParam("username")String userName, @RequestParam("password") String passWord){
		Authentication authentication =
				authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(userName, passWord));
		if(authentication.isAuthenticated()) {
			Cookie cookie = new Cookie("JwtToken", jwtUtil.generateToken(userName));
			cookie.setSecure(true);
			cookie.setHttpOnly(true);
			cookie.setMaxAge(300);
			cookie.setPath("/");
			serveletResponse.addCookie(cookie);
			
			Cookie refreshCookie= new Cookie("JwtRefreshToken", jwtUtil.generateRefreshToken(userName));
			refreshCookie.setSecure(true);
			refreshCookie.setHttpOnly(true);
			refreshCookie.setMaxAge(3000);
			refreshCookie.setPath("/home/refresh");
			serveletResponse.addCookie(refreshCookie);
			
			return "Success";
		}else {
			return null;
		}
	}
	
}
