package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class BookManagerTest {
    private BookManager bookManager;

    @BeforeEach
    void setup() {
        bookManager = new BookManager();
    }

    @Test
    @DisplayName("Test menambahkan buku")
    void testAddBook() {
        Book book = new Book("Pemrograman", "Andi", 2020);
        bookManager.addBook(book);
        assertEquals(1, bookManager.getBookCount());
    }

    @Test
    @DisplayName("Test menghapus buku yang ada")
    void testRemoveExistingBook() {
        Book book = new Book("Basis Data", "Erlangga", 2021);
        bookManager.addBook(book);

        boolean removed = bookManager.removeBook("Basis Data");
        assertTrue(removed);
        assertEquals(0, bookManager.getBookCount());
    }

    @Test
    @DisplayName("Test menghapus buku yang tidak ada")
    void testRemoveNonExistingBook() {
        boolean removed = bookManager.removeBook("Tidak Ada");
        assertFalse(removed);
    }

    @Test
    @DisplayName("Test mencari buku berdasarkan author")
    void testFindBooksByAuthor() {
        Book book1 = new Book("Java", "John Doe", 2020);
        Book book2 = new Book("Python", "John Doe", 2021);
        bookManager.addBook(book1);
        bookManager.addBook(book2);

        List<Book> books = bookManager.findBooksByAuthor("John Doe");
        assertEquals(2, books.size());
    }

    @Test
    @DisplayName("Test mendapatkan semua buku")
    void testGetAllBooks() {
        Book book1 = new Book("Java", "John Doe", 2020);
        Book book2 = new Book("Python", "Jane Doe", 2021);
        bookManager.addBook(book1);
        bookManager.addBook(book2);

        List<Book> books = bookManager.getAllBooks();
        assertEquals(2, books.size());
    }
}
