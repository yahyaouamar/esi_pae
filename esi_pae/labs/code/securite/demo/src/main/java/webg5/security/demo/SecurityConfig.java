package webg5.security.demo;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.crypto.password.PasswordEncoder;

import lombok.extern.slf4j.Slf4j;

@Configuration
@EnableWebSecurity
@Slf4j
public class SecurityConfig extends WebSecurityConfigurerAdapter {
    @Autowired
    DataSource dataSource;

    @Autowired
    PasswordEncoder pwdEncoder;

    @Override
    protected void configure(AuthenticationManagerBuilder auth) throws Exception {
        System.out.println("Encodeur: " + pwdEncoder);
        System.out.println(pwdEncoder.encode("passwd"));
        auth.jdbcAuthentication()
            .dataSource(dataSource)
            .withDefaultSchema()
            .passwordEncoder(pwdEncoder)
            .withUser(
                User.withUsername("user")
                    .password(pwdEncoder.encode("passwd"))
                    .roles("USER")
                )
            ;          
    }
}