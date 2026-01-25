package com.feponiel.agora.infrastructure.http.payloads;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class CreateAccountPayload {
  
  @NotBlank(message = "The name is required!")
  @Size(min = 1, max = 50, message = "Name must have between 1 and 50 characters!")
  private String name;

  @NotBlank(message = "The username is required!")
  @Size(min = 1, max = 30, message = "Username must have between 1 and 30 characters!")
  private String username;
  
  @NotBlank(message = "The email is required!")
  @Email(message = "Invalid email!")
  private String email;

  @NotBlank(message = "The password is required!")
  @Size(min = 8, message = "Password must have at least 8 characters!")
  private String password;
}
