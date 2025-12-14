package be.storm.stockmanagementspring.dl.entities.order;

import be.storm.stockmanagementspring.dl.entities.person.Client;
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
public class ClientOrder extends Order{

  @ManyToOne(fetch = FetchType.EAGER)
  private Client client;

  public ClientOrder(UUID id, LocalDateTime orderDate, String comment, Client client) {
    super(id, orderDate, comment);
    this.client = client;
  }



}
