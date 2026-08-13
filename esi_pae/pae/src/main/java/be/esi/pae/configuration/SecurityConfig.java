package be.esi.pae.configuration;

import javax.sql.DataSource;
import org.springframework.boot.autoconfigure.security.servlet.PathRequest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.embedded.EmbeddedDatabaseBuilder;
import org.springframework.jdbc.datasource.embedded.EmbeddedDatabaseType;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityCustomizer;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.jdbc.JdbcDaoImpl;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.servlet.util.matcher.MvcRequestMatcher;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;
import org.springframework.web.servlet.handler.HandlerMappingIntrospector;

@Configuration
public class SecurityConfig {

        @Bean
        public UserDetailsManager users(DataSource dataSource) {

                /**
                 //creation en brut des utilisateurs
                  
                 PasswordEncoder encoder =
                 PasswordEncoderFactories.createDelegatingPasswordEncoder();
                 
                 String secret1 = encoder.encode("nri");
                 String secret2 = encoder.encode("yahya");
                 String secret3 = encoder.encode("tst");
                 
                 UserDetails user1 = User.withUsername("jlc")
                 .password("secret1")
                 .authorities("ENSEIGNANT")
                 .build();
                 UserDetails user2 = User.withUsername("intruder")
                 .password("secret2")
                 .authorities("ÉTUDIANT")
                 .build();
                 UserDetails user3 = User.withUsername("tgb")
                 .password("secret3")
                 .authorities("SECRÉTARIAT")
                 .build();
                 
                 JdbcUserDetailsManager users = new JdbcUserDetailsManager(dataSource);
                 // InMemoryUserDetailsManager users = new InMemoryUserDetailsManager();
                 
                 users.createUser(user1);
                 users.createUser(user2);
                 users.createUser(user3);
                 return users;
                 */
                JdbcUserDetailsManager users = new JdbcUserDetailsManager(dataSource);
                users.setUsersByUsernameQuery("select username, password, enabled from user where username=?");
                users.setAuthoritiesByUsernameQuery("select username, authority from authority where username=?");
                return users;
        }

        @Bean
        DataSource dataSource() {
                return new EmbeddedDatabaseBuilder()
                                .setType(EmbeddedDatabaseType.H2)
                                .addScript(JdbcDaoImpl.DEFAULT_USER_SCHEMA_DDL_LOCATION)
                                .build();
        }

        @Bean
        public SecurityFilterChain securityFilterChain(HttpSecurity http, HandlerMappingIntrospector introspector)
                        throws Exception {
                MvcRequestMatcher.Builder mvcMatcherBuilder = new MvcRequestMatcher.Builder(introspector);
                http
                                .formLogin(Customizer.withDefaults())
                                .authorizeHttpRequests((authz) -> authz
                                                .mvcMatchers("/").permitAll()
                                                .mvcMatchers("/courses").authenticated().hasAuthority("SECRÉTARIAT")
                                                .mvcMatchers("/students").authenticated().hasAuthority("SECRÉTARIAT")
                                                .mvcMatchers("/associateCourseWithStudent").authenticated()
                                                .hasAuthority("SECRÉTARIAT")
                                                .mvcMatchers("/addStudent").authenticated().hasAuthority("SECRÉTARIAT")
                                                .mvcMatchers("/associateStudentWithCourse").authenticated()
                                                .hasAuthority("SECRÉTARIAT"))
                                .exceptionHandling(error -> error
                                                .accessDeniedPage("/"))
                                .logout(logout -> logout.logoutSuccessUrl("/"));
                return http.build();
        }

        // to access h2, we ignore all the routes
        @Bean
        public WebSecurityCustomizer webSecurityCustomizer() {
                return (web) -> web.ignoring().requestMatchers(new AntPathRequestMatcher("/h2-console/**"));
        }

}