package be.storm.stockmanagementspring.api.models.dtos;

import be.storm.stockmanagementspring.dl.entities.Article;
import be.storm.stockmanagementspring.dl.entities.Category;
import be.storm.stockmanagementspring.dl.entities.enums.VAT;
import java.util.UUID;

public record ArticleDetailsDTO(
    UUID id,
    String designation,
    double unitPriceExcludingTax,
    double unitPriceIncludingTax,
    VAT vat,
    String picture,
    Category category
) {

  public static ArticleDetailsDTO fromArticle(Article article) {

    return new ArticleDetailsDTO(article.getId(), article.getDesignation(), article.getUnitPriceExcludingTax()/100D, article.getUnitPriceIncludingTax()/100D, article.getVat(), article.getPicture(), article.getCategory());

  }



}
