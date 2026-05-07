package ch.bbw.pr.tresorbackend.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * RegisterUser
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegisterUser {

   @NotBlank(message = "First name must not be empty")
   private String firstName;

   @NotBlank(message = "Last name must not be empty")
   private String lastName;

   @NotBlank(message = "Email must not be empty")
   @Email(message = "Email must be valid")
   private String email;

   @NotBlank(message = "Password must not be empty")
   private String password;

   @NotBlank(message = "Password confirmation must not be empty")
   private String passwordConfirmation;
}