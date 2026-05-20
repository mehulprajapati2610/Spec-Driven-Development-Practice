package com.example.medicine.service;

import com.example.medicine.dto.AuthRequest;
import com.example.medicine.dto.AuthResponse;
import com.example.medicine.entity.User;
import com.example.medicine.repository.UserRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthenticationService {
  private final AuthenticationManager authenticationManager;
  private final UserRepository userRepository;
  private final PasswordEncoder passwordEncoder;
  private final JwtService jwtService;

  public AuthenticationService(
      AuthenticationManager authenticationManager,
      UserRepository userRepository,
      PasswordEncoder passwordEncoder,
      JwtService jwtService) {
    this.authenticationManager = authenticationManager;
    this.userRepository = userRepository;
    this.passwordEncoder = passwordEncoder;
    this.jwtService = jwtService;
  }

  public AuthResponse authenticate(AuthRequest request) {
    try {
      Authentication authentication = authenticationManager.authenticate(
          new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));
      User user = userRepository.findByUsername(request.getUsername())
          .orElseThrow(() -> new IllegalStateException("User not found"));
      String token = jwtService.generateToken(user.getUsername());
      return new AuthResponse(token);
    } catch (AuthenticationException e) {
      throw new IllegalStateException("Invalid login credentials", e);
    }
  }
}
