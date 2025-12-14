package be.storm.stockmanagementspring.dl.entities.order;

import be.storm.stockmanagementspring.dl.entities.BaseEntity;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.Entity;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import java.util.UUID;
import jdk.jfr.Timestamp;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
@Table(name = "order_")
@Getter
@Setter
@NoArgsConstructor
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public class Order extends BaseEntity {

  @Column(nullable = false)
  private LocalDateTime orderDate;

  @Column(nullable = true, length = 255)
  private String comment;

  public Order(UUID id, LocalDateTime orderDate, String comment) {
    super(id);
    this.orderDate = orderDate;
    this.comment = comment;
  }

}
