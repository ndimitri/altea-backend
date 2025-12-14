package be.storm.stockmanagementspring.api.models.forms.extern;

import be.storm.stockmanagementspring.api.models.enums.ExternType;
import be.storm.stockmanagementspring.api.models.forms.AddressForm;
import be.storm.stockmanagementspring.dl.entities.Address;
import be.storm.stockmanagementspring.dl.entities.person.Client;
import be.storm.stockmanagementspring.dl.entities.person.Extern;
import be.storm.stockmanagementspring.dl.entities.person.Supplier;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;


public record ExternForm(
    @NotBlank @Size(max = 123)
String firstName,
@NotBlank @Size(max = 80)
String lastName,
@NotBlank @Email @Size(max = 320)
String email,
@NotNull
AddressForm address,
@NotBlank @Size(max = 17)
String phoneNumber,
@NotNull
ExternType externType
) {

  public Extern toExtern(){
    return switch(externType){
      case CLIENT -> new Client(firstName, lastName, email, address.toAddress(), phoneNumber);
      case SUPPLIER -> new Supplier(firstName, lastName, email, address.toAddress(), phoneNumber);
    };
  }


}
