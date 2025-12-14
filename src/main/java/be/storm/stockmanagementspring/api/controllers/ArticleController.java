package be.storm.stockmanagementspring.api.controllers;


import be.storm.stockmanagementspring.bll.services.ArticleService;
import be.storm.stockmanagementspring.bll.services.CategoryService;

import be.storm.stockmanagementspring.dal.repositories.ArticleRepository;
import be.storm.stockmanagementspring.dl.entities.Article;
import be.storm.stockmanagementspring.dl.entities.Category;

import be.storm.stockmanagementspring.api.models.dtos.ArticleCategoryDTO;
import be.storm.stockmanagementspring.api.models.dtos.ArticleDTO;
import be.storm.stockmanagementspring.api.models.dtos.ArticleDetailsDTO;
import be.storm.stockmanagementspring.api.models.forms.article.ArticleForm;
import be.storm.stockmanagementspring.api.models.forms.article.ArticleUpdateForm;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;

import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@RestController
@RequiredArgsConstructor
@RequestMapping("/article")
public class ArticleController {

  private final ArticleService articleService;
  private final CategoryService categoryService;
  private final ArticleRepository articleRepository;

  @GetMapping
  public ResponseEntity<List<ArticleDTO>> index() {
    List<ArticleDTO> articles = articleService.findAllPresentArticles().stream()
        .map(ArticleDTO::fromArticle)
        .toList();

    return ResponseEntity.ok(articles);
  }

  @GetMapping("/{id}")
  public ResponseEntity<ArticleDetailsDTO> getById( @PathVariable UUID id) {
    Article article = articleService.findById(id);
    ArticleDetailsDTO articleDetailsDTO = ArticleDetailsDTO.fromArticle(article);

    return ResponseEntity.ok(articleDetailsDTO);
  }

  @GetMapping("/category/{categoryId}")
  public String getByCategoryId(@PathVariable UUID categoryId, Model model) {
    List<ArticleCategoryDTO> articles = articleService.findByCategory(categoryId).stream().map(ArticleCategoryDTO::fromArticle).toList();

    model.addAttribute("articles", articles);


    return "article/category";

  }

  @PostMapping
  public ResponseEntity<Void> createArticle(@Valid @RequestBody ArticleForm articleForm, BindingResult bindingResult){

    if(bindingResult.hasErrors()){

      List<String> errors = bindingResult.getAllErrors().stream().map(
          DefaultMessageSourceResolvable::getDefaultMessage).toList();

    }

    Category category = categoryService.findById(articleForm.categoryId());
    Article article = articleForm.toArticle();
    article.setCategory(category);

    Article createdArticle = articleService.save(article, articleForm.image());

    URI location = ServletUriComponentsBuilder.fromCurrentRequestUri().
        path("/{id}").
        buildAndExpand(createdArticle.getId())
        .toUri();

    return ResponseEntity.created(location).build();

  }

  @DeleteMapping("{id}")
  public ResponseEntity<Void> deleteArticle(@PathVariable UUID id){

    if(!articleRepository.existsById(id)){
      throw new IllegalArgumentException("Article does not exist");
    }
    articleService.delete(id);

    return ResponseEntity.noContent().build();
  }


  @PutMapping("/{id}")
  public ResponseEntity<Void> updateArticle(@Valid @RequestBody ArticleUpdateForm articleUpdateForm, BindingResult bindingResult){

    if(bindingResult.hasErrors()){
      List<String> errors = bindingResult.getAllErrors().stream().map(
          DefaultMessageSourceResolvable::getDefaultMessage).toList();

    }

    Article article = articleUpdateForm.toArticle();
    article.setCategory(categoryService.findById(articleUpdateForm.categoryId()));
    articleService.update(article, articleUpdateForm.image());
    return ResponseEntity.noContent().build();



  }
}

