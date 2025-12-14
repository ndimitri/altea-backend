package be.storm.stockmanagementspring.api.models.dtos;

import be.storm.stockmanagementspring.dl.entities.Article;
import be.storm.stockmanagementspring.dl.entities.Category;
import java.util.UUID;

public record ArticleCategoryDTO(
    UUID id,
    String designation,
    double unitPriceExcludingTax,
    double unitPriceIncludingTax,
    double VATaddedValue,
    int quantity,
    Category category

) {


  public static ArticleCategoryDTO fromArticle(Article a) {


    return new ArticleCategoryDTO(
        a.getId(),
        a.getDesignation(),
        a.getUnitPriceExcludingTax()/100D,
        a.getUnitPriceIncludingTax()/100D,
        a.getAddedValue()/100D,
        a.getStock().getCurrentQuantity(),
        a.getCategory()
    );

  }
}
