package com.example.medicine;

import com.example.medicine.entity.User;
import com.example.medicine.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

  @Bean
  CommandLineRunner initialize(UserRepository userRepository, PasswordEncoder passwordEncoder) {
    return args -> {
      if (userRepository.findByUsername("user").isEmpty()) {
        User defaultUser = new User();
        defaultUser.setUsername("user");
        defaultUser.setPassword(passwordEncoder.encode("password"));
        userRepository.save(defaultUser);
      }
    };
  }
}
