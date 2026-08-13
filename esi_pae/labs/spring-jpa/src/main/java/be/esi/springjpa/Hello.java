package be.esi.springjpa;

import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class Hello implements CommandLineRunner {

    @Autowired
    private UserDB userDB;

    @Override
    public void run(String... args) {
        log.info(userDB.findAll().toString());
        userDB.save(new User("PBT", "Bettens"));
        log.info(userDB.findAll().toString());
    }
}
