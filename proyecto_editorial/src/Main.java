import Model.Libro;
import Model.Disco;
import Model.Video;
import Model.Idioma;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        String titulo;
        double precio ;
        int aniopublicacion;
        int numeropaginas;

        Scanner input = new Scanner(System.in).useLocale(Locale.US);

        System.out.println("bienvenido ala editorial");
        System.out.println("vamos a crear un lbbro");
        System.out.println("ingrese el titulo del libro");
        titulo=input.nextLine();
        System.out.println("ingrese el precio del libro");
        precio=input.nextDouble();
        System.out.println("ingrese año de publicacion del libro");
        aniopublicacion= input.nextInt();
        System.out.println("ingrese numero de paginas del libro");
        numeropaginas= input.nextInt();
        input.nextLine(); // limpiar buffer
        Libro milibro= new Libro(titulo,precio,aniopublicacion,numeropaginas);
        System.out.println(milibro);

        float duracionMinutos;

        System.out.println(" ");
        System.out.println("ingrese titulo del  disco");
        titulo=input.nextLine();
        System.out.println("ingrese precio del  disco");
        precio=input.nextDouble();
        System.out.println("ingrese duracion del  disco");
        duracionMinutos=input.nextFloat();
        input.nextLine(); // limpiar buffer
        Disco midisco= new Disco(titulo, precio, duracionMinutos);
        System.out.println(midisco);

        // ─── Video ───────────────────────────────────────────────
        float duracionHoras;
        Idioma idioma;

        System.out.println(" ");
        System.out.println("ingrese titulo del video");
        titulo = input.nextLine();
        System.out.println("ingrese precio del video");
        precio = input.nextDouble();
        System.out.println("ingrese duracion en horas del video");
        duracionHoras = input.nextFloat();
        System.out.println("ingrese el idioma del video:");
        System.out.println("  1. ESPAÑOL");
        System.out.println("  2. INGLES");
        System.out.println("  3. PORTUGUES");
        int opcionIdioma = input.nextInt();
        input.nextLine(); // limpiar buffer
        switch (opcionIdioma) {
            case 1: idioma = Idioma.ESPAÑOL; break;
            case 2: idioma = Idioma.INGLES; break;
            case 3: idioma = Idioma.PORTUGUES; break;
            default:
                System.out.println("Opcion invalida, se asigna ESPAÑOL por defecto");
                idioma = Idioma.ESPAÑOL;
        }
        Video mivideo = new Video(titulo, precio, idioma, duracionHoras);
        System.out.println(mivideo);
    }
}
