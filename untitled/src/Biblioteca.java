public class Biblioteca {
    private Libro[] libros = new Libro[10];
    private int total = 0;
    public void agregarLibro(Libro l) { libros[total++] = l; }
    public void mostrar() { for(int i=0; i<total; i++) System.out.println(libros[i]); }
}