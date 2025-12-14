package be.storm.stockmanagementspring.api.models.forms.article;


import be.storm.stockmanagementspring.dl.entities.Article;
import be.storm.stockmanagementspring.dl.entities.enums.VAT;
import be.storm.stockmanagementspring.api.validators.annotations.ImageFormat;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import java.util.UUID;
import org.springframework.web.multipart.MultipartFile;


public record ArticleUpdateForm (
    @NotBlank(message = "Required field")
    String designation,
    @Min(0)
    double unitPriceExcludingTax,
// Initialisation par défaut de la TVA à 21%
    VAT vat,
    @ImageFormat
    MultipartFile image,
    UUID categoryId,
    UUID id,
    String imageUrl

){


  public Article toArticle() {
    return new Article(
        this.id,
        this.designation,
        (long) (this.unitPriceExcludingTax() * 100),
        this.vat
    );
  }
}
