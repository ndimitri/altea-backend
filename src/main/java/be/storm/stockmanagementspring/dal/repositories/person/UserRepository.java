package be.storm.stockmanagementspring.dal.repositories.person;

import be.storm.stockmanagementspring.dl.entities.person.User;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {

  @Query("select u from User u where u.email ilike :email")
  Optional<User> findByEmail(String email);

  @Query("select count(u)>0 from User u where u.email ilike :email")
  boolean existsByEmail(String email);

}
