package be.storm.stockmanagementspring.api.models.dtos.person;

import be.storm.stockmanagementspring.api.models.enums.ExternType;
import be.storm.stockmanagementspring.dl.entities.person.Client;
import be.storm.stockmanagementspring.dl.entities.person.Extern;
import java.util.UUID;

  public record ExternAdminDTO(
      UUID id,
      String firstName,
      String lastName,
      String email,
      AddressDTO address,
      String phoneNumber,
      ExternType externType,
      boolean isActivated
  ) {

    public static ExternAdminDTO fromExtern(
        Extern extern) {

      return new be.storm.stockmanagementspring.api.models.dtos.person.ExternAdminDTO(
          extern.getId(),
          extern.getFirstName(),
          extern.getLastName(),
          extern.getEmail(),
          AddressDTO.fromAddress(extern.getAddress()),
          extern.getPhoneNumber(),
          extern instanceof Client ? ExternType.CLIENT : ExternType.SUPPLIER,
          extern.isActived()
      );

    }

}
