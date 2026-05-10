package net.engineeringdigest.journalApp.services;

import net.engineeringdigest.journalApp.repository.UserRepository;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
@ActiveProfiles("dev")
public class UserServiceTests {

    @Autowired
    public UserRepository userRepository;

    @Disabled
    @Test
    public void testAdd(){

        assertNotNull(userRepository.findByUsername("anin-920"));
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "anin-20",
            "anin-920",
    })
    public void testParameterAdd( String name){

        assertNotNull(userRepository.findByUsername(name));
    }

}
