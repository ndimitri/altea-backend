package be.storm.stockmanagementspring.dl.entities.order;

import be.storm.stockmanagementspring.dl.entities.person.Supplier;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToOne;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Getter @Setter
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true) @ToString(callSuper = true)
public class SupplierOrder extends Order{

  @ManyToOne(fetch = FetchType.EAGER)
  private Supplier supplier;

  public SupplierOrder(UUID id, LocalDateTime orderDate, String comment, Supplier supplier) {
    super(id, orderDate, comment);
    this.supplier = supplier;
  }
}
