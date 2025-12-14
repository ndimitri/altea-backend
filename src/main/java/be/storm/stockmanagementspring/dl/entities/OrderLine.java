package be.storm.stockmanagementspring.dl.entities;


import be.storm.stockmanagementspring.dl.entities.order.Order;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.validation.constraints.Min;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.validator.constraints.Range;

@Entity
@Getter
@NoArgsConstructor
@EqualsAndHashCode @ToString
public class OrderLine {

  @EmbeddedId
  private OrderLineId id;

  @Column(nullable = false)
  @Range(min = 0)
  private int quantity;

  @ManyToOne(fetch = FetchType.EAGER)
  @MapsId("orderId")
  private Order order;

  @ManyToOne(fetch = FetchType.EAGER)
  @MapsId("articleId")
  private Article article;

  public OrderLine(int quantity, Order order, Article article) {
    this.id = new OrderLineId(order.getId(), article.getId());
    this.quantity = quantity;
    this.order = order;
    this.article = article;
  }

  @Embeddable
  @Getter @Setter
  @EqualsAndHashCode @ToString
  @NoArgsConstructor
  @AllArgsConstructor
  public static class OrderLineId{
    private UUID orderId;
    private UUID articleId;
  }

}
