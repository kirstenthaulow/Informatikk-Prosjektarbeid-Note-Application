package note.rest;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest

public class RestServerApplicationTest {
    

    @Test
    void mainMethodTest() {
        // Calling the main method to ensure it is covered by tests
        RestServerApplication.main(new String[]{});
    }
    
}
