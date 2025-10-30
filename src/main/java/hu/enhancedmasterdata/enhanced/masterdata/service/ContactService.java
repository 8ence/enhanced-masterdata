package hu.enhancedmasterdata.enhanced.masterdata.service;

import hu.enhancedmasterdata.enhanced.masterdata.entity.Contact;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ContactService {

    List<Contact> findAll();

    Contact findById(int id);

    Contact save(Contact contact);

    List<Contact> findContactForAddress(int addressId);

    Contact updateContact(int id, Contact contact);

    void deleteById(int id);

}
