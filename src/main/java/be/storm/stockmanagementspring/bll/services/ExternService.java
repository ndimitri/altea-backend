package be.storm.stockmanagementspring.bll.services;


import be.storm.stockmanagementspring.dl.entities.person.Extern;
import java.util.List;
import java.util.UUID;


public interface ExternService {

  Extern save(Extern extern);

  List<Extern> findAll();

  Extern findById(UUID id);

  void delete(UUID id);

  boolean existsById(UUID id);

}
