package be.storm.stockmanagementspring.dl.entities.person;

import be.storm.stockmanagementspring.dl.entities.Role;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

@Entity
@Table(name = "user_")
@EqualsAndHashCode(callSuper = true) @ToString(callSuper = true)
public class User extends Person implements UserDetails {

  @Setter @Getter
  @Column(nullable = false)
  private String password;

  @ManyToMany(fetch = FetchType.EAGER)
  private final Set<Role> roles;

  public User() {
    this.roles = new HashSet<>();
  }

  public User(UUID id, String firstName, String lastName, String email, String password) {
    super(id, firstName, lastName, email);
    this.roles = new HashSet<>();
    this.password = password;
  }

  public User(String email, String password) {
    super(email);
    this.password = password;
    this.roles = new HashSet<>();
  }

  public User(String firstName, String lastName, String email) {
    super(firstName, lastName, email);
    this.roles = new HashSet<>();
  }

  public Set<Role> getRoles() {
    return Set.copyOf(roles);
  }

  public void addRole(Role role){
    roles.add(role);
  }

  public void removeRole(Role role){
    roles.remove(role);
  }

  @Override
  public Collection<? extends GrantedAuthority> getAuthorities() {
    return roles.stream().map(role -> new SimpleGrantedAuthority(role.getName())).toList();
  }

  @Override
  public String getUsername() {
    return this.getEmail();
  }

  @Override
  public boolean isAccountNonExpired() {
    return true;
  }

  @Override
  public boolean isAccountNonLocked() {
    return true;
  }

  @Override
  public boolean isCredentialsNonExpired() {
    return true;
  }

  @Override
  public boolean isEnabled() {
    return true;
  }
}
