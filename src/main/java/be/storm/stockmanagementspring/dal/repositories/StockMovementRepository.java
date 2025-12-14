package be.storm.stockmanagementspring.dal.repositories;

import be.storm.stockmanagementspring.dl.entities.StockMovement;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StockMovementRepository extends JpaRepository<StockMovement, UUID> {

}
