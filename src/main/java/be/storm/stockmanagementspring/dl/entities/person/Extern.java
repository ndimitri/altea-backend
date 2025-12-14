package be.storm.stockmanagementspring.dl.entities.person;

import be.storm.stockmanagementspring.dl.entities.Address;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import java.util.UUID;
import jdk.jfr.BooleanFlag;
import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.SQLDelete;


@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "extern_type")
//@SQLDelete(sql = "update Extern set is_activated = false where id  = ?")
@Getter
@Setter()
@NoArgsConstructor
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public abstract class Extern extends Person {

  @Embedded
  private Address address;

  @Column(nullable = true, length = 17)
  private String phoneNumber;

  @Column(nullable = false)
  private boolean isActived;

  public Extern(UUID id, String firstName, String lastName, String email, Address address, String phoneNumber) {
    super(id, firstName, lastName, email);
    this.address = address;
    this.phoneNumber = phoneNumber;
    this.isActived = true;
  }

  public Extern(String firstName, String lastName, String email, Address address, String phoneNumber) {
    setFirstName(firstName);
    setLastName(lastName);
    setEmail(email);
    this.address = address;
    this.phoneNumber = phoneNumber;
    this.isActived = true;
  }




}
