package hu.enhancedmasterdata.enhanced.masterdata.repository;

import hu.enhancedmasterdata.enhanced.masterdata.entity.Address;
import hu.enhancedmasterdata.enhanced.masterdata.enums.AddressStructure;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.util.List;
import java.util.Optional;

@RepositoryRestResource(path = "addresses")
public interface AddressRepository extends JpaRepository<Address, Integer> {

    Optional<Address> findByPersonIdAndAddressStructure(int personId, AddressStructure addressStructure);
    boolean existsByPersonIdAndAddressStructure(int personId, AddressStructure addressStructure);

    List<Address> findByPerson_Id(int personId);
}
