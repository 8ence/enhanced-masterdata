package hu.enhancedmasterdata.enhanced.masterdata.controller;

import hu.enhancedmasterdata.enhanced.masterdata.dto.PersonDto;
import hu.enhancedmasterdata.enhanced.masterdata.entity.Person;
import hu.enhancedmasterdata.enhanced.masterdata.service.PersonService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/people")
public class PersonRestController {

    private final PersonService personService;

    public PersonRestController(PersonService personService) {
        this.personService = personService;
    }

    @GetMapping("/all")
    public List<PersonDto> getAllPersons() {
        return personService.findAll();
    }

    @GetMapping("/findById/{id}")
    public PersonDto getPerson(@PathVariable int id) {
        return personService.findById(id);
    }

    @PostMapping("/save")
    public PersonDto savePerson(@RequestBody Person person) {
        return personService.save(person);
    }

    @PutMapping("/update/{id}")
    public PersonDto updatePerson(@PathVariable int id, @RequestBody Person person) {
        return personService.updatePerson(id, person);
    }

    @DeleteMapping("delete/{id}")
    public void deletePerson(@PathVariable int id) {
        personService.deleteById(id);

    }
}
