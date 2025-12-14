package be.storm.stockmanagementspring.bll.services.impls;

import be.storm.stockmanagementspring.bll.services.ArticleService;
import be.storm.stockmanagementspring.dal.repositories.ArticleRepository;
import be.storm.stockmanagementspring.dal.repositories.StockRepository;
import be.storm.stockmanagementspring.dl.entities.Article;
import be.storm.stockmanagementspring.dl.entities.Stock;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
@RequiredArgsConstructor
public class ArticleServiceImpl implements ArticleService {

  private final ArticleRepository articleRepository;
  private final StockRepository stockRepository;


  @Override
  public Article findById(UUID id) {
    return articleRepository.findById(id).orElseThrow();
  }

  @Override
  public Article save(Article article, MultipartFile image)  {

    if(articleRepository.existByDesignation(article.getDesignation())){
      throw new IllegalArgumentException("Designation already exist");
    }

    article.setId(UUID.randomUUID());

    if(image != null && !image.isEmpty()){
      article.setPicture(saveImage(image));
    }
    Article newArticle = articleRepository.save(article);

    stockRepository.save(new Stock(UUID.randomUUID(), 0, newArticle));
    return newArticle;
  }

  @Override
  public void delete(UUID id) {
    articleRepository.deleteById(id);
  }

//  @Override
//  public List<Article> findAll() {
//    return articleRepository.findAll();
//  }

  @Override
  public List<Article> findByCategory(UUID categoryId) {
    return articleRepository.findArticlesByCategoryId(categoryId);
  }

  @Override
  public List<Article> findAllPresentArticles() {
    return articleRepository.findAllPresentsArticles();
  }

  @Override
  public void update(Article article, MultipartFile image) {
    Article existingArticle = articleRepository.findById(article.getId()).orElseThrow();

    if(articleRepository.existByDesignationAndId(article.getId(), article.getDesignation())){
      throw new IllegalArgumentException("Designation does not match");
    }

    existingArticle.setDesignation(article.getDesignation());
    existingArticle.setUnitPriceExcludingTax(article.getUnitPriceExcludingTax());
    existingArticle.setVat(article.getVat());
    existingArticle.setCategory(article.getCategory());

    if(image != null && !image.isEmpty()){
      article.setPicture(saveImage(image));
    }

    articleRepository.save(existingArticle);
  }


  private String saveImage(MultipartFile image) {
    String imageName = UUID.randomUUID() + "_" + image.getOriginalFilename();
    Path imagePath = Path.of(System.getProperty("user.dir"), "images", imageName);
    try {
      Files.write(imagePath, image.getBytes());
     return imageName;
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
  }

}
