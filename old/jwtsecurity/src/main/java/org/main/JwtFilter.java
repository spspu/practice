package org.main;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cglib.proxy.CallbackFilter;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.lang.reflect.Method;

@Component
public class JwtFilter extends OncePerRequestFilter {
    @Autowired
    private JwtToken jwtToken;
    @Autowired
    private UserDetailsService userDetailsService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        System.out.println("filter called");
        String token = request.getHeader("Authorization");
        //token processing
        if(token != null && token.startsWith("Bearer")){
            token=token.substring(7);
            boolean expired = jwtToken.isExpired(token);
            if (!expired) {
                String username = jwtToken.getUsernameFromToken(token);
                if (username != null) {
                    UserDetails userDetails = userDetailsService.loadUserByUsername(username);
                    if (userDetails != null) {
                        UsernamePasswordAuthenticationToken userAuth = new UsernamePasswordAuthenticationToken(userDetails,token,userDetails.getAuthorities());
                        SecurityContextHolder.getContext().setAuthentication(userAuth);
                    }else
//                        throw new MyException.InvalidUser("UserDetails Not Found");
                        System.out.println("UserDetails Not Found");
                }else
//                    throw new MyException.InvalidUser("Username Not Found");
                    System.out.println("Username Not Found");
            }else
//                throw new MyException.InvalidJwtToken("Token Expired");
                System.out.println("Token Expired");
        }else
//            throw new MyException.InvalidJwtToken("Token Not Found");
            System.out.println("Token Not Found");
        filterChain.doFilter(request, response);
    }
}
