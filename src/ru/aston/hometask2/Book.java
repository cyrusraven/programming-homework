package ru.aston.hometask2;

import java.util.Objects;

public class Book {
    private String title;
    private String author;
    private int pageCount;
    private int year;

    public Book() {}

    public Book(String author, int pageCount, String title, int year) {
        this.author = author;
        this.pageCount = pageCount;
        this.title = title;
        this.year = year;
    }

    public String getAuthor() {
        return author;
    }

    public int getPageCount() {
        return pageCount;
    }

    public String getTitle() {
        return title;
    }

    public int getYear() {
        return year;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return year == book.year &&
                pageCount == book.pageCount &&
                Objects.equals(title, book.title) &&
                Objects.equals(author, book.author);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, author, year, pageCount);
    }

    @Override
    public String toString() {
        return String.format("'%s' %s (%d г.) - %d стр.", title, author, year, pageCount);
    }
}
