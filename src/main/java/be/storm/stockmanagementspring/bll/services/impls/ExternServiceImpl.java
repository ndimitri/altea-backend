package be.storm.stockmanagementspring.bll.services.impls;

import be.storm.stockmanagementspring.bll.services.ExternService;
import be.storm.stockmanagementspring.dal.repositories.person.ClientRepository;
import be.storm.stockmanagementspring.dal.repositories.person.ExternRepository;
import be.storm.stockmanagementspring.dal.repositories.person.SupplierRepository;
import be.storm.stockmanagementspring.dl.entities.person.Client;
import be.storm.stockmanagementspring.dl.entities.person.Extern;
import be.storm.stockmanagementspring.dl.entities.person.Supplier;

import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class ExternServiceImpl implements ExternService {

  private final ExternRepository externRepository;

  @Override
  public Extern save(Extern extern) {
    if(externRepository.existsByEmail(extern.getEmail())) {
      throw new RuntimeException("Extern already exists");
    }

    extern.setId(UUID.randomUUID());

    return externRepository.save(extern);
  }

  @Override
  public List<Extern> findAll() {
    return externRepository.findAll();
  }

  @Override
  public Extern findById(UUID id) {
    return externRepository.findById(id).orElseThrow();
  }

  @Override
  public void delete(UUID id) {
    externRepository.deleteById(id);
  }

  @Override
  public boolean existsById(UUID id) {
    return externRepository.existsById(id);
  }
}
