package hu.enhancedmasterdata.enhanced.masterdata.repository;

import hu.enhancedmasterdata.enhanced.masterdata.entity.Contact;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ContactRepository extends JpaRepository<Contact, Integer> {

    List<Contact> findByAddress_Id(int addressId);
}
