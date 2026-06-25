package ru.aston.hometask2;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class Main {
    private static final String FILE_PATH = "Info";
    public static void main(String[] args) {
        try {
            List<Student> students = loadStudentsFromFile(FILE_PATH);
            processAndDisplayStudents(students);
        } catch (IOException e) {
            System.err.println("Ошибка при чтении файла: " + e.getMessage());
        }
    }

    private static List<Student> loadStudentsFromFile(String filePath) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        return mapper.readValue(
                new File(filePath),
                new TypeReference<List<Student>>() {}
        );
    }

    private static void processAndDisplayStudents(List<Student> students) {
        students.stream()
                .peek(System.out::println)
                .flatMap(student -> student.getBooks().stream())
                .sorted((Book b1, Book b2) -> Integer.compare(b1.getPageCount(), b2.getPageCount()))
                .distinct()
                .filter(book -> book.getYear() > 2000)
                .limit(3)
                .map(Book::getYear)
                .findFirst()
                .ifPresentOrElse(
                        year -> System.out.println("\nНайден год выпуска книги: " + year),
                        () -> System.out.println("\nКнига, выпущенная после 2000 года, не найдена")
                );
    }
}
