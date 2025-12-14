package be.storm.stockmanagementspring.dl.entities;

import be.storm.stockmanagementspring.dl.entities.enums.StockMovementType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Min;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.validator.constraints.Range;

@Entity
@Getter
@Setter
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true) @ToString(callSuper = true)
public class StockMovement extends BaseEntity{

  @Column(nullable = false)
  @Enumerated(EnumType.STRING)
  private StockMovementType movementType;

  @Column(nullable = false)
  @Range(min = 0)
  private int quantity;

  @Column(nullable = false)
  private LocalDateTime movementDate;

  @ManyToOne(fetch = FetchType.EAGER)
  private Article article;

  public StockMovement(UUID id, StockMovementType movementType, int quantity,
      LocalDateTime movementDate, Article article) {
    super(id);
    this.movementType = movementType;
    this.quantity = quantity;
    this.movementDate = movementDate;
    this.article = article;
  }
}
