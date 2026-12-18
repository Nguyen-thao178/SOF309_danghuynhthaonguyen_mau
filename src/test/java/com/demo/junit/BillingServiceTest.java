package com.demo.junit;

import com.demo.repository.DataStore;
import com.demo.service.BillingService;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

class BillingServiceTest {
    private final BillingService s = new BillingService();

    @BeforeEach
    void reset() {
        DataStore.getInstance().reset();
    }

    @Test
    void TC_JU_10() {
        assertEquals(200, s.calculateBill(100, 2, null), 0.001);
    }

    @Test
    void TC_JU_11() {
        assertEquals(270, s.calculateBill(100, 3, null), 0.001);
    }

    @Test
    void TC_JU_12() {
        assertEquals(510, s.calculateBill(100, 6, null), 0.001);
    }

    @Test
    void TC_JU_13() {
        assertEquals(945000, s.calculateBill(350000, 3, "BHYT20"), 0.001);
    }

    @Test
    void TC_JU_14() {
        assertEquals(800000, s.calculateBill(1000000, 1, "BHYT20"), 0.001);
    }

    @Test
    void TC_JU_15() {
        assertEquals(3800000, s.calculateBill(5000000, 1, "VIPCARE"), 0.001);
    }

    @Test
    void TC_JU_16() {
        assertThrows(IllegalArgumentException.class, () -> s.calculateBill(100, 51, null));
    }
}
