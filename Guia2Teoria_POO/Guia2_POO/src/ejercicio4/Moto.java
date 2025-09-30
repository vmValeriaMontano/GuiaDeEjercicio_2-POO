package ejercicio4;

public class Moto  extends Vehiculo{
    //atributo extra para solo esta clase
    private int cilindraje;

    public Moto(String marca, String modelo, int annio, int cilindraje){
        super(marca, modelo, annio);//llammamos al contructor heredado
        this.cilindraje = cilindraje;
    }

    @Override
    public String mostrarInfo(){
        return super.mostrarInfo() + "\nCilindraje: "+ cilindraje;
    }
}
