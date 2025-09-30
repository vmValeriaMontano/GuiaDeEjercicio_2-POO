package ejercicio3;

import javax.swing.*;
import java.util.ArrayList;

public class EmpleadoMain {
    public static void main(String[] args) {
        ArrayList<Empleado> empleados = new ArrayList<>();
        int opcion;

        do {
            String menu = """
                    Menú de Empleados
                    1. Agregar empleado
                    2. Listar empleados
                    3. Buscar empleado por ID
                    4. Eliminar empleado
                    5. Salir
                    """;

            opcion = Integer.parseInt(JOptionPane.showInputDialog(menu));

            switch (opcion) {
                case 1 : { // Agregar empleado
                    int id = 0;
                    while (true){
                        try{
                            id = Integer.parseInt(JOptionPane.showInputDialog("Ingrese ID del empleado:"));
                        }catch (Exception e){
                            JOptionPane.showMessageDialog(null, "Ingrese el id en número");
                            continue;
                        }
                        break;
                    }

                    //  Validar que no se repita el ID
                    boolean existe = false;
                    for (Empleado emp : empleados) {
                        if (emp.getId() == id) { // ahora con ==
                            existe = true;
                            break;
                        }
                    }
                    if (existe) {
                        JOptionPane.showMessageDialog(null, " El ID ya existe. Intente con otro.");
                    } else {
                        String nombre;
                        String puesto;
                        double salario;

                        while (true){
                             nombre = JOptionPane.showInputDialog("Ingrese nombre:");
                            if (noNum(nombre)) {
                                JOptionPane.showMessageDialog(null, "Porfavor no ingrese números.");
                                continue;
                            }break;
                        }

                        while (true){
                            puesto = JOptionPane.showInputDialog("Ingrese puesto:");
                            if (noNum(puesto)) {
                                JOptionPane.showMessageDialog(null, "Porfavor no ingrese números.");
                                continue;
                            }break;
                        }

                        while (true){
                            try{
                                salario = Double.parseDouble(JOptionPane.showInputDialog("Ingrese salario:"));
                            }catch (Exception e){
                                JOptionPane.showMessageDialog(null, "Porfavor no ingrese letras.");
                                continue;
                            }
                            break;
                        }

                        empleados.add(new Empleado(id, nombre, puesto, salario));
                        JOptionPane.showMessageDialog(null, " Empleado agregado correctamente.");
                    }
                    break; //para devolvernos
                }

                case 2 : { // Listar empleados
                    if (empleados.isEmpty()) {
                        JOptionPane.showMessageDialog(null, " No hay empleados registrados.");
                    } else {
                        StringBuilder lista = new StringBuilder(" Lista de Empleados:\n\n");
                        for (Empleado emp : empleados) {
                            lista.append(emp.EmpleadoInfo()).append("\n-------------------\n");
                        }
                        JOptionPane.showMessageDialog(null, lista.toString());
                    }
                    break; //para devolvernos
                }

                case 3 : { // Buscar empleado por ID
                    int idBuscar = Integer.parseInt(JOptionPane.showInputDialog("Ingrese ID a buscar:"));
                    boolean encontrado = false;
                    for (Empleado emp : empleados) {
                        if (emp.getId() == idBuscar) { // comparar con ==
                            JOptionPane.showMessageDialog(null, " Empleado encontrado:\n\n" + emp.EmpleadoInfo());
                            encontrado = true;
                            break;
                        }
                    }
                    if (!encontrado) {
                        JOptionPane.showMessageDialog(null, " No se encontró un empleado con ese ID.");
                    }
                    break; //para devolvernos
                }

                case 4 : { // Eliminar empleado
                    int idEliminar = Integer.parseInt(JOptionPane.showInputDialog("Ingrese ID a eliminar:"));
                    Empleado eliminar = null;
                    for (Empleado emp : empleados) {
                        if (emp.getId() == idEliminar) {
                            eliminar = emp;
                            break;
                        }
                    }
                    if (eliminar != null) {
                        empleados.remove(eliminar);
                        JOptionPane.showMessageDialog(null, " Empleado eliminado correctamente.");
                    } else {
                        JOptionPane.showMessageDialog(null, " No se encontró un empleado con ese ID.");
                    }
                    break; //para devolvernos
                }

                case 5 : JOptionPane.showMessageDialog(null, " Saliendo del sistema...");
                    break; //para devolvernos

                default : JOptionPane.showMessageDialog(null, " Opción inválida.");
                    break; //para devolvernos
            }
        } while (opcion != 5);
    }

    //validar no sea numero
    public static boolean noNum(String cadena){
        if (cadena.isBlank()) {
            return true;
        }
        try {
            Integer.parseInt(cadena); // Para enteros
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
