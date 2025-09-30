package ejercicio1;
import javax.swing.*;
import java.util.ArrayList;

public class EstudianteMain {
    public static void main(String[] args){
        //nuestra lista de estudiantes
        ArrayList<Estudiante> listaEstudiantes = new ArrayList<>();
            //agregamos nuestros pirmeros 3 estudiantes
        listaEstudiantes.add(new Estudiante("Valeria Montano", "MG250290", "Sistemas",
                new double[]{7.5, 8.0,6.5}));
        listaEstudiantes.add(new Estudiante("Santiago Mejía", "SM252066", "Marketing",
                new double[]{5.0, 4.5,6.0}));
        listaEstudiantes.add(new Estudiante("Azucena Gonzalez", "AG253322", "Idiomas",
                new double[]{9.0, 8.5,9.5}));

        //recorremos el arrgelo para mostrar la lista
        // Mostrar cada estudiante en una ventana emergente
        for(Estudiante est: listaEstudiantes) {
            JOptionPane.showMessageDialog(null, est.mostrarInfo(),
                    "Información del Estudiante", JOptionPane.INFORMATION_MESSAGE);
        }
    }
}
