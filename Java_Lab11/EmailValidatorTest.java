import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.regex.*;

public class EmailValidatorTest {

    @Test
    public void testEmailValidation() {
        String regex = "^[A-Za-z0-9+_.-]+@([A-Za-z0-9-]+\\.)+[A-Za-z]{2,}$";
        Pattern pattern = Pattern.compile(regex);

        assertTrue(pattern.matcher("test@example.com").matches());
        assertTrue(pattern.matcher("test@stu.vistula.edu.pl").matches());
        assertFalse(pattern.matcher("test@examplecom").matches());
        assertFalse(pattern.matcher("test@vistula..pl").matches());
    }
}