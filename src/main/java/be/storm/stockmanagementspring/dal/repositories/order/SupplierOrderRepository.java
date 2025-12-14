package be.storm.stockmanagementspring.dal.repositories.order;

import be.storm.stockmanagementspring.dl.entities.order.SupplierOrder;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SupplierOrderRepository extends JpaRepository<SupplierOrder, UUID> {

}
