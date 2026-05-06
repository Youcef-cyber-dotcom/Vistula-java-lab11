import java.io.*;
import java.nio.file.*;
import java.util.regex.*;
import java.util.List;

public class StudentFilter {
    public static void filterTopStudents(Path input, Path output) throws IOException {
        List<String> lines = Files.readAllLines(input);
        PrintWriter writer = new PrintWriter(Files.newBufferedWriter(output));
        Pattern pattern = Pattern.compile("5");

        for (String line : lines) {
            if (pattern.matcher(line).find()) {
                writer.println(line);
            }
        }
        writer.close();
    }
}