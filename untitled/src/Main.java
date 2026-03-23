public class Main {
    public static void main(String[] args) {
        Biblioteca miBiblioteca = new Biblioteca();

        miBiblioteca.agregarLibro(new Libro("El Quijote", "Cervantes"));
        miBiblioteca.agregarLibro(new Libro("1984", "George Orwell"));

        // Acción: Mejora la salida visual
        System.out.println("\n************************************");
        System.out.println("  -------- CATÁLOGO BIBLIOTECA -------  ");
        System.out.println("************************************");

        miBiblioteca.mostrarLibros();

        System.out.println("************************************\n");
    }
}