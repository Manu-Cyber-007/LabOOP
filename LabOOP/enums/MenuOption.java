package LabOOP.enums;

public enum MenuOption {
    ADD(1),
    SHOW_ALL(2),
    REMOVE_BY_TITLE(3),
    REMOVE_OLD(4),
    SEARCH_BY_AUTHOR(5),
    EXIT(0);

    private int code;

    MenuOption(int code) {
        this.code = code;
    }

    public static MenuOption fromCode(int code) {
        for (MenuOption option : MenuOption.values()) {
            if (option.code == code) {
                return option;
            }
        }
        return null;
    }

    public static void printMenu() {
        System.out.println("\n--- Biblioteca ---");
        System.out.println("1. Agregar libro");
        System.out.println("2. Mostrar todos los libros");
        System.out.println("3. Eliminar libro por título");
        System.out.println("4. Eliminar libros anteriores al año");
        System.out.println("5. Buscar libros por autor");
        System.out.println("0. Salir");
        System.out.print("Seleccione una opción: ");
    }
}