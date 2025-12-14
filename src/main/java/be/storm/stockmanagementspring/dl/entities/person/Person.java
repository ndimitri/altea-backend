package be.storm.stockmanagementspring.dl.entities.person;

import be.storm.stockmanagementspring.dl.entities.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.MappedSuperclass;
import java.util.UUID;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

//@Entity
//@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS
@MappedSuperclass
@Getter
@Setter
@NoArgsConstructor
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public abstract class Person extends BaseEntity {

  @Column(nullable = false, length = 123)
  private String firstName;

  @Column(nullable = false , length = 80)
  private String lastName;

  @Column(nullable = false ,  unique = true, length = 320)
  private String email;

  public Person(UUID id, String firstName, String lastName, String email) {
    super(id);
    this.firstName = firstName;
    this.lastName = lastName;
    this.email = email;
  }

  public Person(String firstName, String lastName, String email) {
    this.firstName = firstName;
    this.lastName = lastName;
    this.email = email;
  }

  public Person(String email) {
    this.email = email;
  }
}
