package be.storm.stockmanagementspring.dl.entities;

import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;


@MappedSuperclass
@Getter
@NoArgsConstructor
@EqualsAndHashCode(of = {"id"})
@ToString
public abstract class BaseEntity {

  @Id
  @Setter
  private UUID id;

  @CreationTimestamp
  private LocalDateTime createdAt;

  @UpdateTimestamp
  private LocalDateTime updatedAt;

  public BaseEntity(UUID id) {
    this.id = id;
  }

}
