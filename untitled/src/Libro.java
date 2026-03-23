public class Libro {
    private String titulo, autor;
    public Libro(String t, String a) { this.titulo = t; this.autor = a; }
    @Override
    public String toString() { return titulo + " de " + autor; }
}