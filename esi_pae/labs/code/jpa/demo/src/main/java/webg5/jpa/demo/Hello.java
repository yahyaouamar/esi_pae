package webg5.jpa.demo;

import org.graalvm.compiler.lir.CompositeValue.Component;
import org.springframework.boot.CommandLineRunner;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class Hello implements CommandLineRunner {

    @Override
    public void run(String... args) {
        log.info("Hello, world !"); 
    }
}