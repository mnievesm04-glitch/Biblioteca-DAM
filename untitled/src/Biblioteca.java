public class Biblioteca {
    // Acción: "Usaremos un array de objetos de tipo Libro"
    private Libro[] libros = new Libro[10];
    private int total = 0;

    public Biblioteca() {
        // Constructor inicial
    }

    // Acción: "Añade el metodo agregarLibro(Libro l)"
    public void agregarLibro(Libro l) {
        if (total < libros.length) {
            libros[total] = l;
            total++;
            System.out.println("Añadido al array: " + l.getTitulo());
        }
    }

    // Acción: "Añade el metodo mostrarLibros()"
    public void mostrarLibros() {
        for (int i = 0; i < total; i++) {
            System.out.println(libros[i].toString());
        }
    }
}