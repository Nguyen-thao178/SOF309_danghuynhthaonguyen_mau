package com.demo.junit;

import com.demo.repository.DataStore;
import com.demo.service.ClinicService;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

class ClinicServiceTest {
    private final ClinicService s = new ClinicService();

    @BeforeEach
    void reset() {
        DataStore.getInstance().reset();
    }

    @Test
    void TC_JU_06() {
        assertEquals("DV-X", s.create(" dv-x ","AB",1,0,"CD").getCode());
    }

    @Test
    void TC_JU_07() {
        assertEquals(200, s.create("ABC","AB",50000000,200,"CD").getQuota());
    }

    @Test
    void TC_JU_08() {
        assertThrows(IllegalArgumentException.class, () -> s.create("ABC","AB",0,1,"CD"));
    }

    @Test
    void TC_JU_09() {
        assertThrows(IllegalArgumentException.class, () -> s.create("ABC","AB",1,201,"CD"));
    }
}
