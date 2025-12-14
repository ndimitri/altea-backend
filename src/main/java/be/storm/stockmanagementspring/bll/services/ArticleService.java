package be.storm.stockmanagementspring.bll.services;

import be.storm.stockmanagementspring.dl.entities.Article;
import java.util.List;
import java.util.UUID;
import org.springframework.web.multipart.MultipartFile;

public interface ArticleService {
  Article findById(UUID id);

  Article save(Article article, MultipartFile image);

  void delete(UUID id);

//  List<Article> findAll();

  List<Article> findByCategory(UUID categoryId);

List<Article> findAllPresentArticles();

void update(Article article, MultipartFile image);

}
