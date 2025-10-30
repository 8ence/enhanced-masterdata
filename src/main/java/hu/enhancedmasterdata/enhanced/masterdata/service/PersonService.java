package hu.enhancedmasterdata.enhanced.masterdata.service;

import hu.enhancedmasterdata.enhanced.masterdata.dto.PersonDto;
import hu.enhancedmasterdata.enhanced.masterdata.entity.Person;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface PersonService {

    List<PersonDto> findAll();

    PersonDto findById(int id);

    PersonDto save(Person person);

    void deleteById(int id);

    PersonDto updatePerson(int id, Person person);
}
