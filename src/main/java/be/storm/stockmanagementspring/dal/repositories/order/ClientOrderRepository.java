package be.storm.stockmanagementspring.dal.repositories.order;

import be.storm.stockmanagementspring.dl.entities.person.Client;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClientOrderRepository extends JpaRepository<Client, UUID> {

}
