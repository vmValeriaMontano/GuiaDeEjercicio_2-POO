package ejercicio2;

import javax.swing.*;

public class RectanguloMain {
    public static void main(String[] args){
        //creamos un rectangulo
        Rectangulo rectangulo = new Rectangulo(10,5);

        //creamos un cuadrado
        Rectangulo cuadrado = new Rectangulo(7);

        //mostramos la info
        JOptionPane.showMessageDialog(null, "RECTANGULO\n"+rectangulo.mostrarInfo()+","+
                "Resultado"+ JOptionPane.INFORMATION_MESSAGE);

        JOptionPane.showMessageDialog(null, "CUADRADO\n"+cuadrado.mostrarInfo()+","+
                "Resultado"+ JOptionPane.INFORMATION_MESSAGE);
    }

}
