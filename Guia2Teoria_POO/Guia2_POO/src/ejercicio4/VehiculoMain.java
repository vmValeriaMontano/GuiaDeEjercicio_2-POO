package ejercicio4;

import javax.swing.*;

public class VehiculoMain {
    public static void main(String[] args) {
        //Creamos objetos Auto
        Auto auto1 = new Auto("Toyota", "Hilux", 2020, 4);
        Auto auto2 = new Auto("Honda", "Civic", 2022, 2);

        //Creamos objetos Moto
        Moto moto1 = new Moto("Yamahe", "R1", 2021, 1000);
        Moto moto2 = new Moto("Suzuki", "GSX", 2019, 600);

        //Mostraremos la info
        JOptionPane.showMessageDialog(null, "------AUTO 1------\n" + auto1.mostrarInfo());
        JOptionPane.showMessageDialog(null, "------AUTO 2------\n" + auto2.mostrarInfo());
        JOptionPane.showMessageDialog(null, "------MOTO 1------\n" + moto1.mostrarInfo());
        JOptionPane.showMessageDialog(null, "------MOTO 2------\n" + moto2.mostrarInfo());

    }
}
