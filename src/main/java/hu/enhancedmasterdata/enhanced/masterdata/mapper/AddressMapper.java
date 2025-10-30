package hu.enhancedmasterdata.enhanced.masterdata.mapper;

import hu.enhancedmasterdata.enhanced.masterdata.dto.AddressDto;
import hu.enhancedmasterdata.enhanced.masterdata.entity.Address;

public class AddressMapper {
    public static AddressDto toDto(Address address) {

        return new AddressDto(
            address.getAddressStructure(),
            address.getCountry(),
            address.getCity(),
            address.getZip(),
            address.getStreet(),
            address.getHouseNumber(),
            address.getStatusCode()
        );
    }
}
