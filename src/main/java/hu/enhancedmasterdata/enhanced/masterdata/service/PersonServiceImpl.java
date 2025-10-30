package hu.enhancedmasterdata.enhanced.masterdata.service;

import hu.enhancedmasterdata.enhanced.masterdata.dto.PersonDto;
import hu.enhancedmasterdata.enhanced.masterdata.entity.Person;
import hu.enhancedmasterdata.enhanced.masterdata.mapper.PersonMapper;
import hu.enhancedmasterdata.enhanced.masterdata.repository.PersonRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PersonServiceImpl implements PersonService {

    private final PersonRepository personRepository;

    public PersonServiceImpl(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    @Override
    public List<PersonDto> findAll() {
        List<Person> persons = personRepository.findAll();
        return persons.stream().map(PersonMapper::toDto).toList();
    }

    @Override
    public PersonDto findById(int id) {
        Person person = personRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Person not found with id : " + id));

        return PersonMapper.toDto(person);
    }

    @Override
    public PersonDto save(Person person) {
        Person savePerson = personRepository.save(person);
        return PersonMapper.toDto(savePerson);
    }


    @Override
    public PersonDto updatePerson(int id, Person person) {
        Person updatedPerson = personRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Person not found with id : " + id));

        updatedPerson.setFirstName(person.getFirstName());
        updatedPerson.setLastName(person.getLastName());

        Person savedPerson = personRepository.save(updatedPerson);

        return PersonMapper.toDto(savedPerson);
    }

    @Override
    public void deleteById(int id) {
        Person deletedPerson = personRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Person not found with id : " + id));

        personRepository.deleteById(deletedPerson.getId());
    }
}
