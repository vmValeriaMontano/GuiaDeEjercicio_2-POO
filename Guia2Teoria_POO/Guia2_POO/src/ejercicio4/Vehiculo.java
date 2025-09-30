package ejercicio4;

public class Vehiculo {
    //atributos (esta clase solo se heredara a las demas)
    protected String marca;
    protected String modelo;
    protected int annio;

    //Constructor
    public Vehiculo(String marca,String modelo, int annio){
        this.marca = marca;
        this.modelo = modelo;
        this.annio = annio;
    }

    //Mostramos info
    public String mostrarInfo(){
        return "Marca: " + marca +
                "\nModelo: " + modelo +
                "\nAño: " + annio;
    }
}
