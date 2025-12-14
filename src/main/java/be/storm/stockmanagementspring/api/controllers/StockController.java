package be.storm.stockmanagementspring.api.controllers;

import be.storm.stockmanagementspring.bll.services.StockService;
import be.storm.stockmanagementspring.dl.entities.Stock;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequiredArgsConstructor
@RequestMapping("/stock")
public class StockController {

  private final StockService stockService;

  @GetMapping("/{articleId}")
  public String getById(@PathVariable("articleId") UUID articleId, Model model) {

    Stock stock = stockService.getStockByArticle(articleId);
    model.addAttribute("stock", stock);

    return "stock/details";

  }

}
