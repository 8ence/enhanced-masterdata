package hu.enhancedmasterdata.enhanced.masterdata.controller;

import hu.enhancedmasterdata.enhanced.masterdata.dto.AddressDto;
import hu.enhancedmasterdata.enhanced.masterdata.entity.Address;
import hu.enhancedmasterdata.enhanced.masterdata.mapper.AddressMapper;
import hu.enhancedmasterdata.enhanced.masterdata.service.AddressService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/addresses")
public class AddressRestController {

    private final AddressService addressService;

    public AddressRestController(AddressService addressService ) {
        this.addressService = addressService;

    }

    @GetMapping("/all")
    public List<AddressDto> findAll() {
        return addressService.findAll()
                .stream()
                .map(AddressMapper::toDto)
                .toList();
    }

    @GetMapping("/findById/{id}")
    public AddressDto findById(@PathVariable int id) {

        Address address = addressService.findById(id);

        return AddressMapper.toDto(address);
    }

    @GetMapping("/findByPersonId/{personId}")
    public List<AddressDto> getAddressesForPerson(@PathVariable int personId) {

        List<Address> addresses = addressService.getAddressesForPerson(personId);

        return addresses
                .stream()
                .map(AddressMapper::toDto)
                .toList();
    }

    @PostMapping("/save")
    public AddressDto saveAddress(@RequestBody Address address){

        Address savedAddress = addressService.save(address);

        return AddressMapper.toDto(savedAddress);
    }

    @PutMapping("/update/{id}")
    public AddressDto updateAddress(@PathVariable int id, @RequestBody Address address) {
        Address updateAddress = addressService.updateAddress(id, address);

        return AddressMapper.toDto(updateAddress);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteAddress(@PathVariable int id) {
        addressService.deleteById(id);
    }
}
