package ejercicio1;

public class Estudiante {
    //atributos privados
    private String nombreCompleto;
    private String carnet;
    private String carrera;
    private double [] notas;//aqui guardaremos las 3 notas

    //constructor
    public Estudiante ( String nombreCompleto, String carnet, String carrera, double [] notas){
        this.nombreCompleto = nombreCompleto;
        this.carnet = carnet;
        this.carrera = carrera;
        this.notas = notas;
    }

    //geterrs y setters
    public String getNombreCompleto(){
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto){
        this.nombreCompleto=nombreCompleto;
    }

    public String getCarnet(){
        return carnet;
    }

    public void setCarnet(String carnet){
        this.carnet=carnet;
    }

    public String getCarrera(){
        return carnet;
    }

    public void setCarrera(String carrera){
        this.carrera=carrera;
    }

    public double[] getNotas(){
        return notas;
    }

    public void setNotas (double[] notas){
        this.notas = notas;
    }

    //calcular promedio
    public double calcularPromedio(){
        double suma = 0;
        for (double nota : notas){
            suma += nota;
        }
        return suma /notas.length;
    }

    //revisamos si apruba o reprueba
    public boolean aprueba(){
        return calcularPromedio() >=6.0;
    }

    //mostar la informacion
    public String mostrarInfo(){
        return "Nombre: "+ nombreCompleto+
                "\nCarnet: " + carnet +
                "\nCarrera: " + carrera +
                "\nPromedio: " + calcularPromedio() +
                "\nEstado: " +  (aprueba() ? "Aprobado": "Reprobado");
    }
}
