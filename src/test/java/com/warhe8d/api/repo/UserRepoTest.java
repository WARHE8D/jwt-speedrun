package com.warhe8d.api.repo;

import com.warhe8d.api.models.User;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class UserRepoTest {

    @Autowired
    private UserRepo userRepo;

    @BeforeEach
    void setUp() {
        User user = new User();
        user.setUsername("JohnDoe");
        user.setEmail("john@example.com");
        userRepo.save(user);
    }

    @AfterEach
    void tearDown() {
        userRepo.deleteAll();
    }

    @Test
    void findByUsername_returnsUserWhenFound() {
        Optional<User> result = userRepo.findByUsername("JohnDoe");

        assertTrue(result.isPresent());
        assertEquals("JohnDoe", result.get().getUsername());
    }

    @Test
    void findByUsername_returnsEmptyWhenNotFound() {
        Optional<User> result = userRepo.findByUsername("NonExistentUser");

        assertFalse(result.isPresent());
    }


}