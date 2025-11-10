package com.example.ecommercesite.config;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.context.SecurityContextHolder;

import org.springframework.web.filter.OncePerRequestFilter;
import javax.crypto.SecretKey;
import java.io.IOException;
import java.util.List;



public class JwtTokenValidator extends OncePerRequestFilter {

    /*
    OncePerRequest ensures that doFilter runs once for per request
    Checks each incoming request for a valid JWT token and set the authentication if valid
     */
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        String jwt= request.getHeader("Authorization");

        //'Bearer'- needs to be extracted to get the actual JWT token
        if(jwt != null) {
            jwt = jwt.substring(7);

            try {
                SecretKey key = Keys.hmacShaKeyFor(JWT_CONSTANT.SECRET_KEY.getBytes());
                //Claims provided when JWT tokens are generated - Claims is enough to validated the Jwt Token
                Claims claims = Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(jwt).getBody();
                String email = String.valueOf(claims.get("email"));
                String authorities = String.valueOf(claims.get("authorities"));

                List<GrantedAuthority> auths = AuthorityUtils.commaSeparatedStringToAuthorityList(authorities);
                Authentication authentication = new UsernamePasswordAuthenticationToken(email, null, auths);
                //Once user is logged in
                SecurityContextHolder.getContext().setAuthentication(authentication);

                System.out.println("JWT Token: " + jwt);
            } catch (Exception e) {
                System.out.println("JWT Token: " + jwt);
                throw new BadCredentialsException("Invalid JWT token");
            }
        }

        filterChain.doFilter(request,response);
    }
}
