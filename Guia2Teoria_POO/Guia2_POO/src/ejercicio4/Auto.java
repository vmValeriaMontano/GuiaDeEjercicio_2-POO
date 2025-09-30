package ejercicio4;

public class Auto extends Vehiculo{

    //atributo extra para solo esta clase
    private int numPuertas;

    public Auto(String marca, String modelo, int annio, int numPuertas){
        super(marca, modelo, annio); //llammamos al contructor heredado
        this.numPuertas = numPuertas;
    }

    @Override
    public  String mostrarInfo(){
        return super.mostrarInfo() + "\n Puertas: "+ numPuertas;
    }
}
