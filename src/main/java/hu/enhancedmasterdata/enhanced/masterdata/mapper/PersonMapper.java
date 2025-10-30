package hu.enhancedmasterdata.enhanced.masterdata.mapper;

import hu.enhancedmasterdata.enhanced.masterdata.dto.PersonDto;
import hu.enhancedmasterdata.enhanced.masterdata.entity.Person;

public class PersonMapper {
    public static PersonDto toDto(Person person) {

        return new PersonDto(
                person.getId(),
                person.getFirstName(),
                person.getLastName()
        );
    }

}
