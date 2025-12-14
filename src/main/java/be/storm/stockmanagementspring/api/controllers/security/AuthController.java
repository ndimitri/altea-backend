package be.storm.stockmanagementspring.api.controllers.security;


import be.storm.stockmanagementspring.api.models.dtos.user.UserDTO;
import be.storm.stockmanagementspring.api.models.dtos.user.UserTokenDTO;
import be.storm.stockmanagementspring.api.models.forms.user.LoginForm;
import be.storm.stockmanagementspring.api.models.forms.user.RegisterForm;
import be.storm.stockmanagementspring.bll.services.security.AuthService;
import be.storm.stockmanagementspring.dl.entities.person.User;
import be.storm.stockmanagementspring.il.utils.JwtUtils;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class AuthController {

  private final AuthService authService;
  private final JwtUtils jwtUtils;

  @PostMapping("/login")
  public ResponseEntity<UserTokenDTO> login(
      @Valid @RequestBody LoginForm form
  ) {
    User user = authService.login(form.toUser());

    UserDTO dto = UserDTO.fromUser(user);

    UserTokenDTO tokenDTO = new UserTokenDTO(dto, jwtUtils.generateToken(user) );

    return ResponseEntity.ok(tokenDTO);
  }

//  @PreAuthorize("hasAuthority('ADMIN')")
  @PostMapping("/register")
  public ResponseEntity<Void> register(
      @Valid @RequestBody RegisterForm form
  ){
    authService.register(form.toUser());

    return ResponseEntity.noContent().build();
  }


}
