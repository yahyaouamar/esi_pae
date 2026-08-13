package webg5.security.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * Demo
 */
@SpringBootApplication
public class Demo implements CommandLineRunner {

    @Autowired
    PasswordEncoder pwdEncoder;

    @Override
    public void run(String... args) {
        System.out.println("Encodeur: " + pwdEncoder);
        String v1 = pwdEncoder.encode("passwd");
        String v2 = pwdEncoder.encode("passwd");
        String v3 = new BCryptPasswordEncoder().encode("passwd");
        System.out.println(v1);
        System.out.println(v2);
        System.out.println(v2);
        System.out.println(pwdEncoder.matches("passwd", v1));
        System.out.println(pwdEncoder.matches("passwd", v2));
        System.out.println(pwdEncoder.matches("passwd", v3));
    }
}
