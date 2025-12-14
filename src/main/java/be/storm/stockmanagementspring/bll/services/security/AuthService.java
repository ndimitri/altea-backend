package be.storm.stockmanagementspring.bll.services.security;

import be.storm.stockmanagementspring.dl.entities.person.User;
import org.springframework.security.core.userdetails.UserDetailsService;

public interface AuthService extends UserDetailsService {

  User login(User user);

  void register(User user);

}
