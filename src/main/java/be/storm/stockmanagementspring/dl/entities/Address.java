package be.storm.stockmanagementspring.dl.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Embeddable
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@EqualsAndHashCode @ToString
public class Address {

  @Column(nullable = false, length = 100)
  private String street;
  @Column(nullable = false, length = 100)
  private String city;
  @Column(nullable = true, length = 100)
  private String municipality;
  @Column(nullable = false, length = 10)
  private String zip;

}
