package be.storm.stockmanagementspring.bll.services.impls;

import be.storm.stockmanagementspring.bll.services.StockService;
import be.storm.stockmanagementspring.dal.repositories.StockRepository;
import be.storm.stockmanagementspring.dl.entities.Stock;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StockServiceImpl implements StockService {

  private final StockRepository stockRepository;


  @Override
  public List<Stock> getStocks() {
    return stockRepository.findAll();
  }

  @Override
  public Stock getStockByArticle(UUID articleId) {
    return stockRepository.findByArticle(articleId);
  }

}
