public class Main {
    public static void main(String[] args) {
        // Acción: "Crea la instancia de la biblioteca"
        Biblioteca miBiblioteca = new Biblioteca();

        // Acción: "Crea un par de libros"
        Libro libro1 = new Libro("El Quijote", "Miguel de Cervantes");
        Libro libro2 = new Libro("1984", "George Orwell");

        // Acción: "Llama a agregarLibro"
        miBiblioteca.agregarLibro(libro1);
        miBiblioteca.agregarLibro(libro2);

        // Acción: "Mejora el formato con un System.out.println"
        System.out.println("\n--- Catálogo 2026 ---");

        // Acción: "Llama a mostrarLibros()"
        miBiblioteca.mostrarLibros();

        System.out.println("---------------------\n");
    }
}