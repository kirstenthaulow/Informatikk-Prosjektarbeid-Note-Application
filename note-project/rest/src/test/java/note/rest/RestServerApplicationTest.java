package note.rest;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class RestServerApplicationTest {

    /**
     * Verifies that the main method of the RestServerApplication class runs without
     * errors.
     * Calls the main method of RestServerApplication to ensure it is covered by
     * tests.
     */
    @Test
    void mainMethodTest() {
        RestServerApplication.main(new String[] {});
    }
}