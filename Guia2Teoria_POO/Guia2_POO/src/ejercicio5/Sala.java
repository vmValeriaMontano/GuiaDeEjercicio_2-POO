package ejercicio5;

public class Sala {
    //atributos
    private int numSala;
    private int capacidadTotal;
    private int capacidadDisponible;

    //Constructor
    public Sala(int numSala, int capacidadTotal){
        this.numSala = numSala;
        this.capacidadTotal = capacidadTotal;
        this.capacidadDisponible = capacidadTotal; //inicializalizdada vacia
    }

    public int getNumSala(){
        return numSala;
    }

    public int getCapacidadDisponible() {
        return capacidadDisponible;
    }

    public void reservarAsientos(int catidad){
        capacidadDisponible -= catidad;
    }

    public void cancelarReserva(int cantidad){
        capacidadDisponible += cantidad;
    }

    //mostramos info
    public String salaInfo() {
        return "Sala: " + numSala +
                "\nCapacidad Total: " + capacidadTotal +
                "\nCapacidad Disponible: " + capacidadDisponible;
    }
}
