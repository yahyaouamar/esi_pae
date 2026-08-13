package be.esi.springjpa;

import org.springframework.data.repository.CrudRepository;


public interface UserDB extends CrudRepository<User, String> {

}
