package be.storm.stockmanagementspring.dl.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import java.util.UUID;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Getter
@Setter
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true) @ToString(callSuper = true)
public class Role extends BaseEntity {

  @Column(nullable = false, unique = true, length = 20)
  private String name;

  public Role(UUID id, String role) {
    super(id);
    this.name = role;
  }
}
