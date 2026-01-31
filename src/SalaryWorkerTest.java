import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SalaryWorkerTest {
    SalaryWorker sw;

    @BeforeEach
    void setUp() {
        // First, Last, ID, Title, YOB, HourlyRate(can be 0), AnnualSalary
        sw = new SalaryWorker("Alice", "Accountant", "000004", "Mrs.", 1975, 0, 52000);
    }

    @Test
    void calculateWeeklyPay() {
        // $52,000 / 52 = $1,000
        // Test that 40 hours gives $1000
        assertEquals(1000.0, sw.calculateWeeklyPay(40), 0.01);
        // Test that 50 hours STILL gives $1000
        assertEquals(1000.0, sw.calculateWeeklyPay(50), 0.01);
    }
}