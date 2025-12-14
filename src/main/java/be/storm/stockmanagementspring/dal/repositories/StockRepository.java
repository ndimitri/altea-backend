package be.storm.stockmanagementspring.dal.repositories;

import be.storm.stockmanagementspring.dl.entities.Stock;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface StockRepository extends JpaRepository<Stock, UUID> {

  @Query("select s from Stock s where s.article.id = :articleId")
  Stock findByArticle(UUID articleId);

}
