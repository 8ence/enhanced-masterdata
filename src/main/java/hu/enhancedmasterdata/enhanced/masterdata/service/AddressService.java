package hu.enhancedmasterdata.enhanced.masterdata.service;

import hu.enhancedmasterdata.enhanced.masterdata.entity.Address;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface AddressService {

    List<Address> findAll();

    Address save(Address address);

    Address findById(int id);

    List<Address> getAddressesForPerson(int personId);

    Address updateAddress(int id, Address address);

    void deleteById(int id);
}
