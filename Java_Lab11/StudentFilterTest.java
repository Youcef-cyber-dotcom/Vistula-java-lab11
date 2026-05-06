import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.*;
import java.nio.file.*;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class StudentFilterTest {
    private Path tempInput;
    private Path tempOutput;

    @BeforeEach
    public void setup() throws IOException {
        tempInput = Files.createTempFile("students", ".txt");
        tempOutput = Files.createTempFile("top_students", ".txt");
        Files.write(tempInput, Arrays.asList("Ahmed 4", "Yousef 5", "Anna 3", "Mark 5"));
    }

    @Test
    public void testFilter() throws IOException {
        StudentFilter.filterTopStudents(tempInput, tempOutput);
        List<String> result = Files.readAllLines(tempOutput);
        assertEquals(2, result.size());
        assertTrue(result.get(0).contains("5"));
    }
}