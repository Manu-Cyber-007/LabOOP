package LabOOP.models;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Library {
    private List<Book> books;

    public Library() {
        books = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Libro agregado: " + book.getTitle());
    }

    public void showAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No hay libros en la biblioteca.");
        } else {
            System.out.println("\nCatálogo de libros:");
            for (Book b : books) {
                System.out.println(b);
            }
        }
    }

    public void removeBook(String title) {
        Iterator<Book> it = books.iterator();
        boolean found = false;
        while (it.hasNext()) {
            Book b = it.next();
            if (b.getTitle().equalsIgnoreCase(title)) {
                it.remove();
                System.out.println("Libro eliminado: " + title);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("No se encontró el libro con título: " + title);
        }
    }

    public void removeOldBooks(int yearLimit) {
        Iterator<Book> it = books.iterator();
        int count = 0;
        while (it.hasNext()) {
            Book b = it.next();
            if (b.getYear() < yearLimit) {
                it.remove();
                count++;
            }
        }
        System.out.println("Se eliminaron " + count + " libros anteriores a " + yearLimit);
    }

    public void searchByAuthor(String authorQuery) {
        boolean found = false;
        System.out.println("\nResultados de búsqueda para autor: " + authorQuery);
        for (Book b : books) {
            if (b.getAuthor().toLowerCase().contains(authorQuery.toLowerCase())) {
                System.out.println(b);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No se encontraron libros de ese autor.");
        }
    }
}