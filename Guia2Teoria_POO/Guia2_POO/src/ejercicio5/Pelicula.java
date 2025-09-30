package ejercicio5;

public class Pelicula {
    //atributos
    private String codigo;
    private String titulo;
    private String genero;
    private int duracion; //tiempo en minutos

    //constructor
    public Pelicula(String codigo, String titulo, String genero, int duracion){
        this.codigo = codigo;
        this.titulo = titulo;
        this.genero = genero;
        this.duracion = duracion;
    }

    //getters
    public String getCodigo() {
        return codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public String peliculaInfo(){
        return "Código: " + codigo +
                "\nTítulo: " + titulo +
                "\nGénero: " + genero +
                "\nDuración: " + duracion + " min";
    }
}
