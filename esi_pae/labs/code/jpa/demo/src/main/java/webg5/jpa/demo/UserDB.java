package webg5.jpa.demo;

import org.springframework.data.repository.CrudRepository;

public interface UserDB extends CrudRepository<User,String>{
    
}