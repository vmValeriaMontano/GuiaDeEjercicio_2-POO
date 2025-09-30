package ejercicio2;

public class Rectangulo {
    //atributos
    private double base;
    private double altura;

    //Constructor
    public Rectangulo(double base, double altura){
        this.altura = altura;
        this.base= base;
    }

    //Segundo constructor (sobrecargado para cuadrado)
    public Rectangulo(double lado){
        this.altura= lado;
        this.base = lado;
    }

    //geters y setters

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public double getBase() {
        return base;
    }

    public void setBase(double base) {
        this.base = base;
    }

    //para calcular area
    public double Area(){
        double area;
        area = base * altura;

        return area;
    }

    //para calcular perimetro
    public double Perimetro(){
        double perimetro;
        perimetro = 2 * (base + altura);

        return perimetro;
    }

    //Informacion
    public String mostrarInfo(){
        return "Base: "+ base+
            "\nAltura: " + altura +
            "\nArea: " + Area() +
            "\nPerimetro: " + Perimetro();
    }
}
