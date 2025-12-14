package be.storm.stockmanagementspring.api.models.forms.user;

import be.storm.stockmanagementspring.dl.entities.person.User;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record LoginForm (
    @Email @NotBlank
    String email,
    @NotBlank
    String password
){

  public User toUser() {

    return new User(
      email,
      password
    );

  }



}
