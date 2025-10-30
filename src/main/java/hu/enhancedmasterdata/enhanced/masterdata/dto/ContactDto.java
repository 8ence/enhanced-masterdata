package hu.enhancedmasterdata.enhanced.masterdata.dto;

import hu.enhancedmasterdata.enhanced.masterdata.enums.ContactType;
import hu.enhancedmasterdata.enhanced.masterdata.enums.StatusCode;

public record ContactDto(
        ContactType contactType,
        String contactValue,
        StatusCode statusCode
) {
}
