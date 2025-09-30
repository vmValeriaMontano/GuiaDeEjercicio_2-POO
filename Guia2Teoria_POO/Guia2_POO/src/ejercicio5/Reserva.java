package ejercicio5;

public class Reserva {
    //atributos
    private String nombreCliente;
    private Pelicula pelicula;
    private Sala sala;
    private int numAsientos;

    //constructor
    public Reserva(String nombreCliente, Pelicula pelicula, Sala sala, int numAsientos){
        this.nombreCliente = nombreCliente;
        this.pelicula = pelicula;
        this.sala = sala;
        this.numAsientos = numAsientos;
    }

    public int getNumAsientos() {
        return numAsientos;
    }

    public Sala getSala() {
        return sala;
    }

    //mostrar Info
    public String reservaInfo(){
        return "Cliente: " + nombreCliente +
                "\nPelicula: " + pelicula.getTitulo() +
                "\nSala: " + sala.getNumSala() +
                "\nAsientos: " + numAsientos;
    }
}
