package Model;

public class Video {
    private String titulo;
    private double precio;
    private Idioma idioma;
    private float duracionHoras;

    public Video(String titulo, double precio, Idioma idioma, float duracionHoras) {
        this.titulo = titulo;
        this.precio = precio;
        this.idioma = idioma;
        this.duracionHoras = duracionHoras;
    }

    @Override
    public String toString() {
        return "Video{" +
                "titulo='" + titulo + '\'' +
                ", precio=" + precio +
                ", idioma=" + idioma +
                ", duracionHoras=" + duracionHoras +
                '}';
    }
}
