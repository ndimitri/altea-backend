package be.storm.stockmanagementspring.api.models.dtos.person;

import be.storm.stockmanagementspring.api.models.enums.ExternType;
import be.storm.stockmanagementspring.dl.entities.person.Client;
import be.storm.stockmanagementspring.dl.entities.person.Extern;
import java.util.UUID;

public record ExternDTO(
    UUID id,
    String firstName,
    String lastName,
    String email,
    AddressDTO address,
    String phoneNumber,
    ExternType externType
) {

  public static ExternDTO fromExtern(Extern extern) {

    return new ExternDTO(
        extern.getId(),
        extern.getFirstName(),
        extern.getLastName(),
        extern.getEmail(),
        AddressDTO.fromAddress(extern.getAddress()),
        extern.getPhoneNumber(),
        extern instanceof Client ? ExternType.CLIENT : ExternType.SUPPLIER
    );

  }

}
