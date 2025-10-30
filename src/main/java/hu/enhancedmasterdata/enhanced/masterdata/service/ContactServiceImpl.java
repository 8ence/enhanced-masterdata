package hu.enhancedmasterdata.enhanced.masterdata.service;

import hu.enhancedmasterdata.enhanced.masterdata.entity.Contact;
import hu.enhancedmasterdata.enhanced.masterdata.repository.ContactRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContactServiceImpl implements ContactService {

    private final ContactRepository contactRepository;

    public ContactServiceImpl(ContactRepository contactRepository) {
        this.contactRepository = contactRepository;
    }

    @Override
    public List<Contact> findAll() {
        return contactRepository.findAll();
    }

    @Override
    public Contact findById(int id) {
        return contactRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Doesn't find contact with id : " + id));
    }

    @Override
    public Contact save(Contact contact) {

        return contactRepository.save(contact);
    }

    @Override
    public List<Contact> findContactForAddress(int addressId) {
        return contactRepository.findByAddress_Id(addressId);
    }

    @Override
    public Contact updateContact(int id, Contact contact) {
        Contact updatedContact = contactRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Doesn't find contact with id : " + id));

        updatedContact.setContactType(contact.getContactType());
        updatedContact.setContactValue(contact.getContactValue());
        updatedContact.setStatusCode(contact.getStatusCode());

        return contactRepository.save(updatedContact);
    }

    @Override
    public void deleteById(int id) {
        contactRepository.deleteById(id);
    }
}
