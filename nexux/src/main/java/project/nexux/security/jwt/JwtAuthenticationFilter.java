package project.nexux.security.jwt;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


public class JwtAuthenticationFilter extends OncePerRequestFilter{
	
	@Autowired
	JwtUtil jwtUtil;
	
	@Autowired
	UserDetailsService authenticateService;
	
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		final String header = request.getHeader("Authorization");
		String token = null;
		String userName = null;
		Cookie cookie[] = request.getCookies();
		if(cookie!=null) {
			for(int i =0;i<cookie.length;i++) {
				if(cookie[i].getName().equals("JwtToken")) {
					String tokenName = cookie[i].getName();
					String jwtToken = cookie[i].getValue();
					
					try {
						userName = jwtUtil.extractuserName(jwtToken);
						System.out.println("doFilterInternal username "+ userName);
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					
					if(userName != null && SecurityContextHolder.getContext().getAuthentication() == null) {
						UserDetails userDetails = authenticateService.loadUserByUsername(userName);
						if(jwtUtil.validateToken(userDetails.getUsername(), jwtToken)) {
							UsernamePasswordAuthenticationToken authToken = 
									new UsernamePasswordAuthenticationToken(userDetails,null,userDetails.getAuthorities());
							
							authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
							SecurityContextHolder.getContext().setAuthentication(authToken);
							
						}
					}
					
					
				}
			}
		}else {
		}
		filterChain.doFilter(request, response);
	}

}
