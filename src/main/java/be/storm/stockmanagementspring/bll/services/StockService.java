package be.storm.stockmanagementspring.bll.services;


import be.storm.stockmanagementspring.dl.entities.Stock;
import java.util.List;
import java.util.UUID;


public interface StockService {
  List<Stock> getStocks();

  Stock getStockByArticle(UUID articleId);

}
