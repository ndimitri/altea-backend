package be.storm.stockmanagementspring.api.models.dtos;

import be.storm.stockmanagementspring.dl.entities.Article;
import java.util.UUID;

public record ArticleDTO(
    UUID id,
    String designation,
    double unitPriceExcludingTax,
    double unitPriceIncludingTax,
    String category,
    int quantity
) {

  //Mapping
  public static ArticleDTO fromArticle(Article article) {

    return new ArticleDTO(
        article.getId(),
        article.getDesignation(),
        article.getUnitPriceExcludingTax()/100D,
        article.getUnitPriceIncludingTax()/100D,
        article.getCategory().getDesignation(),
        article.getStock() == null ? 0 : article.getStock().getCurrentQuantity());
  }

}
