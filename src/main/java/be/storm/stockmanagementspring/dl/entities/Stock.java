package be.storm.stockmanagementspring.dl.entities;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToOne;
import java.util.UUID;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Getter
@Setter
@EqualsAndHashCode(callSuper = true) @ToString(callSuper = true)
@NoArgsConstructor
public class Stock extends BaseEntity{

  @Column(nullable = false)
  private int currentQuantity;

  @OneToOne(fetch = FetchType.EAGER, cascade = CascadeType.MERGE)
  private Article article;

  public Stock(UUID id, int currentQuantity, Article article) {
    super(id);
    this.currentQuantity = currentQuantity;
    this.setArticle(article);
  }

  private void setArticle(Article article) {
    this.article = article;
    article.setStock(this);
  }
}
