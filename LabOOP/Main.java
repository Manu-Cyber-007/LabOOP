package LabOOP;

import java.util.InputMismatchException;
import java.util.Scanner;
import LabOOP.models.*;
import LabOOP.enums.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();
        MenuOption option;

        do {
            try {
                MenuOption.printMenu();
                int code = sc.nextInt();
                sc.nextLine(); // limpiar buffer
                option = MenuOption.fromCode(code);

                if (option == null) {
                    System.out.println("Opción inválida. Intente nuevamente.");
                    continue;
                }

                switch (option) {
                    case ADD:
                        System.out.print("Título: ");
                        String title = sc.nextLine();
                        System.out.print("Autor: ");
                        String author = sc.nextLine();
                        System.out.print("Año de publicación: ");
                        int year = sc.nextInt();
                        sc.nextLine();
                        library.addBook(new Book(title, author, year));
                        break;

                    case SHOW_ALL:
                        library.showAllBooks();
                        break;

                    case REMOVE_BY_TITLE:
                        System.out.print("Ingrese el título del libro a eliminar: ");
                        String titleToRemove = sc.nextLine();
                        library.removeBook(titleToRemove);
                        break;

                    case REMOVE_OLD:
                        System.out.print("Ingrese el año límite: ");
                        int yearLimit = sc.nextInt();
                        sc.nextLine();
                        library.removeOldBooks(yearLimit);
                        break;

                    case SEARCH_BY_AUTHOR:
                        System.out.print("Ingrese el nombre del autor: ");
                        String authorQuery = sc.nextLine();
                        library.searchByAuthor(authorQuery);
                        break;

                    case EXIT:
                        System.out.println("Saliendo del gestor de biblioteca...");
                        break;
                }

            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida. Debe ingresar un número.");
                sc.nextLine();
                option = null;
            }
        } while (option != MenuOption.EXIT);

        sc.close();
    }
}