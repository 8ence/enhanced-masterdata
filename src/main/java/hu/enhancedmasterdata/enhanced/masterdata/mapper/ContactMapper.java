package hu.enhancedmasterdata.enhanced.masterdata.mapper;

import hu.enhancedmasterdata.enhanced.masterdata.dto.ContactDto;
import hu.enhancedmasterdata.enhanced.masterdata.entity.Contact;

public class ContactMapper {
    public static ContactDto toDto(Contact contact) {

        return new ContactDto(
                contact.getContactType(),
                contact.getContactValue(),
                contact.getStatusCode()
        );
    }
}
