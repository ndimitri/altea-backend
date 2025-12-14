package be.storm.stockmanagementspring.api.controllers;

import be.storm.stockmanagementspring.api.models.dtos.person.ExternAdminDTO;
import be.storm.stockmanagementspring.api.models.dtos.person.ExternDTO;
import be.storm.stockmanagementspring.api.models.forms.extern.ExternForm;
import be.storm.stockmanagementspring.bll.services.ExternService;
import be.storm.stockmanagementspring.dl.entities.person.Extern;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/extern")
@RequiredArgsConstructor
public class ExternController {

  private final ExternService externService;

  @PostMapping
  public ResponseEntity<Void> createUser(@Valid @RequestBody ExternForm externForm) {
    Extern extern = externService.save(externForm.toExtern());

//    URI location = ServletUriComponentsBuilder.fromCurrentRequest().
//        path("/{id}").
//        buildAndExpand(extern.getId()).toUri();
//
//    return ResponseEntity.created(location).build();

    return ResponseEntity.noContent().build();

  }

  @GetMapping
  public ResponseEntity<List<ExternAdminDTO>> getAllUsers() {
    List<ExternAdminDTO> externs = externService.findAll().stream().map(ExternAdminDTO::fromExtern).toList();

    return ResponseEntity.ok(externs);

  }


  @GetMapping("/{id}")
  public ResponseEntity<ExternDTO> getExternById(@PathVariable UUID id) {
    ExternDTO extern = ExternDTO.fromExtern(externService.findById(id));

    return ResponseEntity.ok(extern);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable UUID id) {

    if(!externService.existsById(id)){
      throw new RuntimeException("Extern not exist");
    }

    externService.delete(id);

    return ResponseEntity.noContent().build();
  }


}
