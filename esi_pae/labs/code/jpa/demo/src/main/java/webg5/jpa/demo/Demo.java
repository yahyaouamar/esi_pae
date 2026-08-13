package webg5.jpa.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootApplication
public class Demo implements CommandLineRunner {

    @Autowired
    private UserDB userDB;

    @Override
    public void run(String... args) {
        log.info(userDB.findAll().toString());
        userDB.save( new User("PBT", "Bettens") );
        log.info(userDB.findAll().toString());
    }
}