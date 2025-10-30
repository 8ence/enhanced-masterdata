package hu.enhancedmasterdata.enhanced.masterdata.controller;

import hu.enhancedmasterdata.enhanced.masterdata.dto.ContactDto;
import hu.enhancedmasterdata.enhanced.masterdata.entity.Contact;
import hu.enhancedmasterdata.enhanced.masterdata.mapper.ContactMapper;
import hu.enhancedmasterdata.enhanced.masterdata.service.ContactService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/contacts")
public class ContactController {

    private final ContactService contactService;

    public ContactController(ContactService contactService) {
        this.contactService = contactService;
    }

    @GetMapping("/findAll")
    public List<ContactDto> findAllContact() {
        return contactService.findAll()
                .stream()
                .map(ContactMapper::toDto)
                .toList();
    }

    @GetMapping("/findById/{id}")
    public ContactDto findById(@PathVariable int id) {
        Contact contact = contactService.findById(id);
        return ContactMapper.toDto(contact);
    }

    @GetMapping("/findByAddressId/{addressId}")
    public List<ContactDto> findByAddressId(@PathVariable int addressId) {
        List <Contact> contacts = contactService.findContactForAddress(addressId);
        return contacts.stream().map(ContactMapper::toDto).toList();
    }

    @PostMapping("/save")
    public ContactDto createContact(@RequestBody Contact contact){
        Contact savedContact = contactService.save(contact);
        return ContactMapper.toDto(savedContact);
    }

    @PutMapping("/update/{id}")
    public ContactDto updateContact(@PathVariable int id, @RequestBody Contact contact) {
        Contact updatedContact = contactService.updateContact(id, contact);
        return ContactMapper.toDto(updatedContact);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteContact(@PathVariable int id) {
        contactService.deleteById(id);
    }
}
