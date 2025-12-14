package be.storm.stockmanagementspring.api.models.dtos.person;

import be.storm.stockmanagementspring.dl.entities.Address;

public record AddressDTO(
    String street,
    String city,
    String municipality,
    String zip
) {

  public static AddressDTO fromAddress(Address address) {
    return new AddressDTO(
        address.getStreet(),
        address.getCity(),
        address.getMunicipality(),
        address.getZip()
    );
  }

}
