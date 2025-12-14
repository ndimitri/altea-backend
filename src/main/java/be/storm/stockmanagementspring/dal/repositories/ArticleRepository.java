package be.storm.stockmanagementspring.dal.repositories;

import be.storm.stockmanagementspring.dl.entities.Article;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface ArticleRepository extends JpaRepository<Article, UUID> {

  @Query("select a from Article a")
  List<Article> findAll();

  @Query("select a from Article a where a.isPresent=true")
  List<Article> findAllPresentsArticles();

//  @Query("select a from Article a where a.designation ilike :designation")
//  Article findByDesignation(String designation);

  @Query("select count(a) > 0 from Article a where a.designation ilike :designation")
  boolean existByDesignation(String designation);

  @Query("select a from Article a where a.category.id = :categoryId and a.isPresent = true")
  List<Article> findArticlesByCategoryId(UUID categoryId);

  @Modifying
  @Query("update Article a set a.isPresent = false where a.id = :id")
  void deleteById( UUID id);

  @Query("select count(a) > 0 from Article a where a.id != :id and a.designation = :designation")
  public boolean existByDesignationAndId(UUID id, String designation);


}
