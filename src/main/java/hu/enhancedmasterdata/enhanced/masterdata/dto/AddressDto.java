package hu.enhancedmasterdata.enhanced.masterdata.dto;

import hu.enhancedmasterdata.enhanced.masterdata.enums.AddressStructure;
import hu.enhancedmasterdata.enhanced.masterdata.enums.StatusCode;

public record AddressDto(
        AddressStructure addressStructure,
        String country,
        String city,
        int zip,
        String street,
        int houseNumber,
        StatusCode statusCode
) {
}
