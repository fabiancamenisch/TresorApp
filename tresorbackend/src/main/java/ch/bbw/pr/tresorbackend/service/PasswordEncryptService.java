package ch.bbw.pr.tresorbackend.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

/**
 * PasswordEncryptService
 * used to hash password and verify match
 */
@Service
public class PasswordEncryptService {

   private final BCryptPasswordEncoder passwordEncoder;
   private final String pepper;

   public PasswordEncryptService(
           @Value("${app.security.password.pepper}") String pepper,
           @Value("${app.security.password.strength:12}") int strength) {
      this.pepper = pepper;
      this.passwordEncoder = new BCryptPasswordEncoder(strength);
   }

   public String hashPassword(String password) {
      return passwordEncoder.encode(password + pepper);
   }

   public boolean doPasswordMatch(String password, String hashedPassword) {
      return passwordEncoder.matches(password + pepper, hashedPassword);
   }
}