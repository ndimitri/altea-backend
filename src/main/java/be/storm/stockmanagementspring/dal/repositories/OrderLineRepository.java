package be.storm.stockmanagementspring.dal.repositories;

import be.storm.stockmanagementspring.dl.entities.OrderLine;
import be.storm.stockmanagementspring.dl.entities.OrderLine.OrderLineId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderLineRepository extends JpaRepository<OrderLine, OrderLineId> {



}
