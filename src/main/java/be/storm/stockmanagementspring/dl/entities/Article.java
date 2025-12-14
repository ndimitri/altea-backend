package be.storm.stockmanagementspring.dl.entities;

import be.storm.stockmanagementspring.dl.entities.enums.VAT;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.validation.constraints.Min;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.validator.constraints.Range;

@Getter
@Entity
@SQLDelete(sql = "update Article set is_deleted = true where id = ?")
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true, of = {"designation", "unitPriceExcludingTax", "vat", "category"})
@ToString(callSuper = true, of = {"designation", "unitPriceExcludingTax", "vat", "category"})
public class Article extends BaseEntity {

  @Setter
  @Column(nullable = false, unique = true, length = 80)
  private String designation;

  @Setter
  @Column(nullable = false)
  @Range(min = 0)
  private long unitPriceExcludingTax;

  @Setter
  @Column(nullable = false)
  @Enumerated(EnumType.STRING)
  private VAT vat;

  @Setter
  @Column(nullable = true)
  private String picture;

  @Setter
  @ManyToOne(fetch = FetchType.EAGER)
  private Category category;

  @OneToOne(mappedBy = "article", fetch = FetchType.EAGER)
  private Stock stock;

  @Setter
  @Column(nullable = false)
  private boolean isPresent;

  public Article(UUID id, String designation, long unitPriceExcludingTax, VAT vat, String picture, Category category) {
    super(id);
    this.designation = designation;
    this.unitPriceExcludingTax = unitPriceExcludingTax;
    this.vat = vat;
    this.picture = picture;
    this.category = category;
    this.isPresent = true;
  }

  public Article(String designation, long unitPriceExcludingTax, VAT vat) {
    this.designation = designation;
    this.unitPriceExcludingTax = unitPriceExcludingTax;
    this.vat = vat;
    this.isPresent = true;
  }
  public Article(UUID id,String designation, long unitPriceExcludingTax, VAT vat) {
    super(id);
    this.designation = designation;
    this.unitPriceExcludingTax = unitPriceExcludingTax;
    this.vat = vat;
    this.isPresent = true;
  }




  protected void setStock(Stock stock){
    this.stock = stock;
  }

  public long getUnitPriceIncludingTax() {
    return getAddedValue() + getUnitPriceExcludingTax();
  }

  public long getAddedValue(){
    BigDecimal vat = BigDecimal.valueOf(this.vat.value,2);
    BigDecimal priceTTE = BigDecimal.valueOf(this.unitPriceExcludingTax);
    BigDecimal addedValue = priceTTE.multiply(vat);

    return addedValue.setScale(0, RoundingMode.HALF_UP).longValue();
  }

}
