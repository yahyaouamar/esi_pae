package webg5.security.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * Demo
 */
@SpringBootApplication
public class Demo implements CommandLineRunner {

    @Override
    public void run(String... args) {
        PasswordEncoder pwdEncoder = new BCryptPasswordEncoder();
        System.out.println(pwdEncoder.encode("passwd"));
    }
}
