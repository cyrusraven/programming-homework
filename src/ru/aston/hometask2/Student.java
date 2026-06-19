package ru.aston.hometask2;

import java.util.List;
import java.util.Objects;

public class Student {
    private String name;
    private List<Book> books;

    public Student() {}

    public Student(List<Book> books, String name) {
        this.books = books;
        this.name = name;
    }

    public List<Book> getBooks() {
        return books;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setBooks(List<Book> books) {
        this.books = books;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return Objects.equals(name, student.name) && Objects.equals(books, student.books);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, books);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Студент: ").append(name).append("\n");
        sb.append("Книги:\n");
        for (Book book : books) {
            sb.append("  - ").append(book).append("\n");
        }
        return sb.toString();
    }
}
