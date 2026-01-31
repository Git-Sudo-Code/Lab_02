import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PersonTest {
    Person p1;

    @BeforeEach
    void setUp() {
        // Order: firstName, lastName, ID, title, YOB 
        p1 = new Person("Bob", "Tester", "000001", "Mr.", 1980);
    }

    @Test
    void testFullName() {
        assertEquals("Bob Tester", p1.fullName());
    }

    @Test
    void testFormalName() {
        assertEquals("Mr. Bob Tester", p1.formalName());
    }

    @Test
    void testGetAge() {
        // Assuming current year is 2026
        assertEquals("46", p1.getAge());
    }

    @Test
    void testToCSV() {
        assertEquals("000001, Bob, Tester, Mr., 1980", p1.toCSV());
    }
}