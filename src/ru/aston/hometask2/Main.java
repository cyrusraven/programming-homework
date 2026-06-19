package ru.aston.hometask2;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            List<Student> students = mapper.readValue(
                    new File("Info"),
                    new TypeReference<List<Student>>() {}
            );

            students.stream()
                    .peek(System.out::println)

                    .flatMap(student -> student.getBooks().stream())

                    .sorted((b1, b2) -> Integer.compare(b1.getPageCount(), b2.getPageCount()))

                    .distinct()

                    .filter(book -> book.getYear() > 2000)

                    .limit(3)

                    .map(Book::getYear)

                    .findFirst()

                    .ifPresentOrElse(
                            year -> System.out.println("\nНайден год выпуска книги: " + year),
                            () -> System.out.println("\nКнига, выпущенная после 2000 года, не найдена")
                    );

        } catch (IOException e) {
            System.err.println("Ошибка при чтении файла: " + e.getMessage());
        }
    }
}
