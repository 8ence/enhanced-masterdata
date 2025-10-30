package hu.enhancedmasterdata.enhanced.masterdata.service;

import hu.enhancedmasterdata.enhanced.masterdata.entity.Address;
import hu.enhancedmasterdata.enhanced.masterdata.repository.AddressRepository;
import hu.enhancedmasterdata.enhanced.masterdata.repository.PersonRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AddressServiceImpl implements AddressService{

    private final AddressRepository addressRepository;
    private final PersonRepository personRepository;

    public AddressServiceImpl(AddressRepository addressRepository, PersonRepository personRepository) {
        this.addressRepository = addressRepository;
        this.personRepository = personRepository;
    }

    @Override
    public List<Address> findAll() {
        return addressRepository.findAll();
    }

    @Override
    public Address findById(int id) {
        return addressRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Doesn't exists an address with id : " + id));
    }

    @Override
    public List<Address> getAddressesForPerson(int personId) {
        return addressRepository.findByPerson_Id(personId);
    }

    @Override
    public Address updateAddress(int id, Address address) {

        Address updatedAddress = addressRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Doesn't exists an address with id : " + id));

        updatedAddress.setAddressStructure(address.getAddressStructure());
        updatedAddress.setCountry(address.getCountry());
        updatedAddress.setCity(address.getCity());
        updatedAddress.setZip(address.getZip());
        updatedAddress.setStreet(address.getStreet());
        updatedAddress.setHouseNumber(address.getHouseNumber());

        return addressRepository.save(updatedAddress);
    }

    @Override
    public void deleteById(int id) {
        Address deletedAddress = addressRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Doesn't exists address with id : " + id));

        addressRepository.deleteById(deletedAddress.getId());
    }

    @Override
    public Address save(Address address) {

        boolean invalidArgument = addressRepository.existsByPersonIdAndAddressStructure(
                address.getPerson().getId(),
                address.getAddressStructure()
        );

        if (invalidArgument) {
            throw new RuntimeException("invalid argument : " + address.getAddressStructure());
        }

        return addressRepository.save(address);
    }
}
