package project.nexux.security;

import java.io.IOException;

import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class InternalAuthenticationFilter extends OncePerRequestFilter{

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		final String headerToken= "FROMNEXUSAPI";
		if(headerToken.equals(request.getHeader("RequestConfirm"))) {
			System.out.println(request.getHeader("RequestConfirm"));
			filterChain.doFilter(request, response);
		}else {
			System.out.println(request.getHeader("RequestConfirm")+"From Else of Internal");
			response.setStatus(403);
			return;
		}
	}

}
