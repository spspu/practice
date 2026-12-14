package org.main.tokenbasedsecurity;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtFilter extends OncePerRequestFilter {
    @Autowired
    private UserDetailsService userDetailsService;
    @Autowired
    private JwtToken jwtToken;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        System.out.println("filter called");
        String token = request.getHeader("Authorization");
        //token processing
        if (token != null && token.startsWith("Bearer")) {
            token = token.substring(7);
            boolean expired = jwtToken.isExpired(token);
            if(!expired){
                String username = jwtToken.getUsernameFromToken(token);
                if (username != null) {
                    UserDetails ud=userDetailsService.loadUserByUsername(username);
                    if (ud != null) {
                        UsernamePasswordAuthenticationToken up = new UsernamePasswordAuthenticationToken(ud, token, ud.getAuthorities());
                        SecurityContextHolder.getContext().setAuthentication(up);
                    }else
                        System.out.println("user-details is null");
                }else
                    System.out.println("username not found in the token");
            }else
                System.out.println("token is expired");
        }else
            System.out.println("token null");
        filterChain.doFilter(request,response);
    }
}
