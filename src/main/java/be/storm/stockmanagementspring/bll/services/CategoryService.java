package be.storm.stockmanagementspring.bll.services;

import be.storm.stockmanagementspring.dl.entities.Category;
import java.util.List;
import java.util.UUID;

public interface CategoryService {

  List<Category> findAll();

  Category findById(UUID id);

}
