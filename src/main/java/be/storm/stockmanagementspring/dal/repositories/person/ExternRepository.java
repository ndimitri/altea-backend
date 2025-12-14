package be.storm.stockmanagementspring.dal.repositories.person;

import be.storm.stockmanagementspring.dl.entities.person.Extern;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ExternRepository extends JpaRepository<Extern, UUID> {

  @Query("select count(e) > 0 from Extern e where e.email ilike :email")
  boolean existsByEmail(String email);

//  @Query("select count(e) > 0 from Extern e where e.id != :id and e.email = :email")
//  public boolean existsByIdAndEmail(UUID id, String email);

}
