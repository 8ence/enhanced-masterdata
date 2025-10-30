package hu.enhancedmasterdata.enhanced.masterdata.repository;

import hu.enhancedmasterdata.enhanced.masterdata.entity.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource(path = "people")
public interface PersonRepository extends JpaRepository<Person, Integer> {

}
