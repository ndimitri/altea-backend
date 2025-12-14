package be.storm.stockmanagementspring.dal.repositories;

import be.storm.stockmanagementspring.dl.entities.Category;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<Category, UUID> {

}
