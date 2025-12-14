package be.storm.stockmanagementspring.api.models.dtos.user;

import be.storm.stockmanagementspring.dl.entities.person.User;
import java.util.List;
import java.util.Set;
import java.util.UUID;

public record UserTokenDTO(
    UserDTO user,
    String token
) {

//  public static UserTokenDTO fromUser(User user) {
//    return new UserTokenDTO(
//    )
//  }

}
