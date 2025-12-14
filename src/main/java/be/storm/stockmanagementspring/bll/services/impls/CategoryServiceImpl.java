package be.storm.stockmanagementspring.bll.services.impls;

import be.storm.stockmanagementspring.bll.services.CategoryService;
import be.storm.stockmanagementspring.dal.repositories.CategoryRepository;
import be.storm.stockmanagementspring.dl.entities.Category;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

  private final CategoryRepository categoryRepository;


  @Override
  public List<Category> findAll() {
    return categoryRepository.findAll();
  }

  @Override
  public Category findById(UUID id) {
    return categoryRepository.findById(id).orElseThrow();
  }
}
