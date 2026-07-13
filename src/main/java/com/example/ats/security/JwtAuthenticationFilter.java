package com.example.ats.security;

import com.example.ats.service.CustomUserDetailsService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final CustomUserDetailsService userDetailsService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        // Question 1: Where is it getting the request and header?
        // Answer: Right here. We extract the "Authorization" header from the incoming HTTP request.
        final String authHeader = request.getHeader("Authorization");
        final String jwt;
        final String userEmail;

        // If there is no header, or it doesn't start with "Bearer ", we stop checking and move on.
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        // We slice off the first 7 characters ("Bearer ") to get just the token string
        jwt = authHeader.substring(7);

        // Question 2: Which line sends it to the JWT service?
        // Answer: Here! We ask JwtService to extract the email from the token payload.
        userEmail = jwtService.extractUsername(jwt); 

        // If we found an email, and the user isn't already authenticated in this session...
        if (userEmail != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            
            // We fetch the user from the database
            UserDetails userDetails = this.userDetailsService.loadUserByUsername(userEmail);

            // Question 3: Where is it receiving "valid" back?
            // Answer: Here! We ask JwtService to do the math and confirm the token is valid for this user.
            if (jwtService.isTokenValid(jwt, userDetails)) {
                
                // If valid, we create an official Spring Security "Badge" (Authentication Token)
                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                        userDetails,
                        null,
                        userDetails.getAuthorities()
                );
                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                
                // We clip the badge onto the user's shirt for the rest of the request
                SecurityContextHolder.getContext().setAuthentication(authToken);
            }
        }
        
        // Question 4: Which line is moving to the controller?
        // Answer: Right here. "filterChain.doFilter" means "I am done checking. Pass this request to the next stop (which is the Controller)!"
        filterChain.doFilter(request, response);
    }
}