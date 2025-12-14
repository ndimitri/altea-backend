package be.storm.stockmanagementspring.dl.entities.person;


import be.storm.stockmanagementspring.dl.entities.Address;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import java.util.UUID;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.SQLDelete;

@Entity
@DiscriminatorValue("supplier")
@SQLDelete(sql = "update Extern set is_activated = false where id  = ?")
@ToString(callSuper = true) @EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
public class Supplier extends Extern{

  public Supplier(UUID id, String firstName, String lastName, String email, Address address, String phoneNumber) {
    super(id, firstName, lastName, email, address, phoneNumber);
  }

  public Supplier(String firstName, String lastName, String email, Address address, String phoneNumber) {
    super(firstName, lastName, email, address, phoneNumber);
  }
}
