package Model;

public class Disco {
    private String titulo;
    private double precio;
    private float duracionMinutos;

    public Disco(String titulo, double precio, float duracionMinutos) {
        this.titulo = titulo;
        this.precio = precio;
        this.duracionMinutos = duracionMinutos;
    }

    @Override
    public String toString() {
        return "Disco{" +
                "titulo='" + titulo + '\'' +
                ", precio=" + precio +
                ", duracionMinutos=" + duracionMinutos +
                '}';
    }
}
