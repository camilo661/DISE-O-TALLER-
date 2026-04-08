package Model;

public class Libro {
    private String titulo;
    private double precio;
    private int anioPublicacion;
    private int numeroPaginas;

    public Libro(String titulo, double precio, int anioPublicacion, int numeroPaginas) {
        this.titulo = titulo;
        this.precio = precio;
        this.anioPublicacion = anioPublicacion;
        this.numeroPaginas = numeroPaginas;
    }

    @Override
    public String toString() {
        return "Libro{" +
                "titulo='" + titulo + '\'' +
                ", precio=" + precio +
                ", anioPublicacion=" + anioPublicacion +
                ", numeroPaginas=" + numeroPaginas +
                '}';
    }
}
