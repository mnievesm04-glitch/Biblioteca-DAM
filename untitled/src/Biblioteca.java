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
        // Recorremos el array usando un bucle for hasta el contador 'total'
        for (int i = 0; i < total; i++) {
            // Imprimimos la posición y el objeto libro (usando su toString)
            System.out.println((i + 1) + ". " + libros[i].toString());
        }
    }

    public void prestarLibro(String titulo) {
        for (int i = 0; i < total; i++) {
            if (libros[i].getTitulo().equalsIgnoreCase(titulo)) {
                if (libros[i].isDisponible()) {
                    libros[i].setDisponible(false);
                    System.out.println(">>> Has retirado: " + titulo);
                } else {
                    System.out.println(">>> El libro ya está prestado.");
                }
                return;
            }
        }
        System.out.println(">>> Libro no encontrado.");
    }

}