import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class WorkerTest {
    Worker w1;

    @BeforeEach
    void setUp() {
        w1 = new Worker("Bob", "Builder", "000001", "Mr.", 1980, 20.0);
    }

    @Test
    void calculateWeeklyPayRegular() {
        // 40 hours * $20 = $800
        assertEquals(800.0, w1.calculateWeeklyPay(40), 0.01);
    }

    @Test
    void calculateWeeklyPayOvertime() {
        // 40 hours * $20 = $800
        // 10 hours * ($20 * 1.5) = $300
        // Total = $1100
        assertEquals(1100.0, w1.calculateWeeklyPay(50), 0.01);
    }

    @Test
    void testInheritance() {
        // Testing that Worker inherited firstName from Person correctly
        assertEquals("Bob", w1.getFirstName());
    }
}