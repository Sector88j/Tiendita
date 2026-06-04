package com.example.login_proyecto.security.filter;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collection;
import java.util.List;

import static com.example.login_proyecto.security.TokenJwtConfig.*;

@Component
public class JwtValidationFilter extends OncePerRequestFilter {

  /*  public JwtValidationFilter(AuthenticationManager authenticationManager){
        super(authenticationManager);
    }*/

    @Override //para validad filtro
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws IOException, ServletException{

        String header = request.getHeader(HEADER_AUTHORIZATION);

        if(header == null || !header.startsWith(PREFIX_TOKEN )){
            chain.doFilter(request, response);
            return;
        }
        String token = header.replace(PREFIX_TOKEN + " ", "");


        try {
            Claims claims = Jwts.parser()
                    .verifyWith(SECRE_KEY)
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();
            String nombre = claims.getSubject();

            List<String> roles = claims.get("authorities" , List.class);

            Collection<? extends GrantedAuthority> authorities =
                    roles.stream()
                            .map(SimpleGrantedAuthority::new).toList();

            UsernamePasswordAuthenticationToken authentication =
                    new UsernamePasswordAuthenticationToken(nombre, null, authorities);

            SecurityContextHolder.getContext().setAuthentication(authentication);
        } catch (JwtException e ){
            SecurityContextHolder.clearContext();
        }
        chain.doFilter(request, response);
    }
}