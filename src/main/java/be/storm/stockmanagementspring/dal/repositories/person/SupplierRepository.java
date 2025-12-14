package be.storm.stockmanagementspring.dal.repositories.person;

import be.storm.stockmanagementspring.dl.entities.person.Supplier;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SupplierRepository extends JpaRepository<Supplier, UUID> {

}
