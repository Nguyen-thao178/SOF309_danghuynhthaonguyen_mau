package com.demo.junit;

import com.demo.repository.DataStore;
import com.demo.service.AuthService;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

class AuthServiceTest {
    private final AuthService s = new AuthService();

    @BeforeEach
    void reset() {
        DataStore.getInstance().reset();
    }

    @Test
    void TC_JU_01() {
        assertEquals("ADMIN", s.login("admin","Admin123").getRole());
    }

    @Test
    void TC_JU_02() {
        assertThrows(IllegalStateException.class, () -> s.login("locked","Locked123"));
    }

    @Test
    void TC_JU_03() {
        assertTrue(s.isValidPassword("abcde1"));
    }

    @Test
    void TC_JU_04() {
        assertFalse(s.isValidPassword("abcd1"));
    }

    @Test
    void TC_JU_05() {
        assertThrows(IllegalArgumentException.class, () -> s.register("admin","a@b.vn","abcde1","abcde1"));
    }
}
