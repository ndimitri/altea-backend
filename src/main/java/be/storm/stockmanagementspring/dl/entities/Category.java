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
public class Category extends BaseEntity {

  @Column(nullable = false, unique = true, length = 80)
  private String designation;

  public Category(UUID id, String designation) {
    super(id);
    this.designation = designation;
  }
}
