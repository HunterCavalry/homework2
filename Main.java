import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) throws IOException {
        try {
            List<Student> students = Files.lines(Paths.get("students.txt"))
                    .map(line -> {
                        String[] parts = line.split(":");
                        List<Book> books = Arrays.stream(parts[1].split(";"))
                                .map(b -> {
                                    String[] data = b.split(",");
                                    return new Book(data[0], Integer.parseInt(data[1]), Integer.parseInt(data[2]));
                                })
                                .collect(Collectors.toList());
                        return new Student(parts[0], books);
                    })
                    .collect(Collectors.toList());

            System.out.println(
                    students.stream()
                            .peek(System.out::println)
                            .map(s -> s.books)
                            .flatMap(Collection::stream)
                            .sorted(Comparator.comparingInt(b -> b.pages))
                            .distinct()
                            .filter(b -> b.year > 2000)
                            .limit(3)
                            .map(b -> b.year)
                            .findFirst()
                            .map(year -> "Found book year: " + year)
                            .orElse("Book not found")
            );
        } catch (IOException e) {
            System.err.println("File read error: " + e.getMessage());
        }
    }
}