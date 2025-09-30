package ejercicio5;

import javax.swing.*;
import java.util.ArrayList;

public class CineMain {
    public static void main(String[] args) {
        ArrayList<Pelicula> peliculas = new ArrayList<>();
        ArrayList<Sala> salas = new ArrayList<>();
        ArrayList<Reserva> reservas = new ArrayList<>();

        int opcion;

        do {
            String menu = """
                    Sistema de Reservas de Cine
                    1. Agregar Película
                    2. Agregar Sala
                    3. Hacer Reserva
                    4. Cancelar Reserva
                    5. Mostrar Reservas
                    6. Salir
                    """;

            opcion = Integer.parseInt(JOptionPane.showInputDialog(menu));

            switch (opcion){
                case 1:{//agregar pelicula
                    String codigo;
                    while (true) {
                        codigo = JOptionPane.showInputDialog("Código de la película:");
                        if (codigo == null || codigo.isBlank()) {
                            JOptionPane.showMessageDialog(null, " El código no puede estar vacío.");
                            continue;
                        }
                        break;
                    }

                    String titulo ;
                    while (true) {
                        titulo = JOptionPane.showInputDialog("Titulo: ");
                        if (titulo == null || titulo.isBlank()) {
                            JOptionPane.showMessageDialog(null, " El título no puede estar vacío.");
                            continue;
                        }
                        break;
                    }

                    String genero;
                    while (true){
                        genero = JOptionPane.showInputDialog("Género: ");
                        if (noNum(genero)) {
                            JOptionPane.showMessageDialog(null, "Porfavor no ingrese números.");
                            continue;
                        }break;
                    }

                    int duracion;
                    while (true) {
                        try {
                            duracion = Integer.parseInt(JOptionPane.showInputDialog("Duración (min):"));
                            if (duracion <= 0) {
                                JOptionPane.showMessageDialog(null, "La duración debe ser mayor que 0.");
                                continue;
                            }
                            break;
                        } catch (Exception e) {
                            JOptionPane.showMessageDialog(null, "Ingrese la duración en números.");
                        }
                    }

                    peliculas.add(new Pelicula(codigo, titulo, genero, duracion));
                    JOptionPane.showMessageDialog(null, "Pelicula agregada.");

                    break;
                }

                case 2 :{ //agregar sala
                    int numSala ;
                    while (true){
                        try{
                            numSala = Integer.parseInt(JOptionPane.showInputDialog("Numero de sala: "));

                            //validar si hay otra sala con el mismo numero
                            boolean existe = false;
                            for (Sala s : salas) {
                                if (s.getNumSala() == numSala) {
                                    existe = true;
                                    break;
                                }
                            }
                            if (existe) {
                                JOptionPane.showMessageDialog(null, " Ya existe una sala con ese número.");
                                continue; // vuelve a pedir otro número
                            }

                        }catch (Exception e){
                            JOptionPane.showMessageDialog(null, "Ingrese el número de sala en número");
                            continue;
                        }
                        break;
                    }

                    int capacidad ;
                    while (true){
                        try{
                            capacidad = Integer.parseInt(JOptionPane.showInputDialog("Capacidad total: "));
                        }catch (Exception e){
                            JOptionPane.showMessageDialog(null, "Ingrese la capacidad en número");
                            continue;
                        }
                        break;
                    }
                    salas.add(new Sala(numSala, capacidad));
                    JOptionPane.showMessageDialog(null, " Sala agregada");

                    break;
                }

                case 3 :{//hacer reserva
                    if(peliculas.isEmpty() || salas.isEmpty()){
                        JOptionPane.showMessageDialog(null, "Debe haber almenos una pelicula y una sala");
                        break;
                    }

                    String nombreCliente ;
                    while (true){
                        nombreCliente = JOptionPane.showInputDialog("Ingrese nombre:");
                        if (noNum(nombreCliente)) {
                            JOptionPane.showMessageDialog(null, "Porfavor no ingrese números o deje vacio el nombre.");
                            continue;
                        }break;
                    }

                    //seleccion de pelicula
                    String listaPeliculas = "Peliculas \n";

                    for (int i =0; i <peliculas.size(); i++){ //recorremos la lista de peliculas
                        listaPeliculas += (i +1 ) + ". " +peliculas.get(i).getTitulo()+ "\n";
                    }

                    int opcionPelicula;
                    while (true) {
                        try {
                            opcionPelicula = Integer.parseInt(JOptionPane.showInputDialog(listaPeliculas + "\nSeleccione una opción:")) - 1;
                            if (opcionPelicula < 0 || opcionPelicula >= peliculas.size()) {
                                JOptionPane.showMessageDialog(null, "Opción no valida.");
                                continue;
                            }
                            break;
                        } catch (Exception e) {
                            JOptionPane.showMessageDialog(null, " Ingrese un número válido.");
                        }
                    }
                    Pelicula pelicula = peliculas.get(opcionPelicula);

                    //seleccion de sala
                    String listaSala = "Salas: \n";
                    for(int i = 0; i< salas.size(); i++){
                        listaSala += (i +1) + ". Sala " + salas.get(i).getNumSala()+
                                "(Disponible: " + salas.get(i).getCapacidadDisponible()+")\n";
                    }

                    int opcionSala;
                    while (true) {
                        try {
                            opcionSala = Integer.parseInt(JOptionPane.showInputDialog(listaSala + "\nSeleccione una opción:")) - 1;
                            if (opcionSala < 0 || opcionSala >= salas.size()) {
                                JOptionPane.showMessageDialog(null, " Opción fuera de rango.");
                                continue;
                            }
                            break;
                        } catch (Exception e) {
                            JOptionPane.showMessageDialog(null, " Ingrese un número válido.");
                        }
                    }
                    Sala sala = salas.get(opcionSala);

                    int asientos;
                    while (true) {
                        try {
                            asientos = Integer.parseInt(JOptionPane.showInputDialog("Número de asientos a reservar:"));
                            if (asientos <= 0) {
                                JOptionPane.showMessageDialog(null, " Ingrese un número positivo de asientos.");
                                continue;
                            }
                            break;
                        } catch (Exception e) {
                            JOptionPane.showMessageDialog(null, " Ingrese un número válido.");
                        }
                    }

                    if (asientos <= sala.getCapacidadDisponible()){
                        sala.reservarAsientos(asientos);
                        reservas.add(new Reserva(nombreCliente, pelicula, sala, asientos));
                        JOptionPane.showMessageDialog(null, "Reserva realizada.");
                    }else {
                        JOptionPane.showMessageDialog(null, "No hay suficientes asientos disponibles.");
                    }
                    break;
                }

                case 4:{//cancelar reserva
                    if(reservas.isEmpty()){
                        JOptionPane.showMessageDialog(null, " No hay reservas");
                        break;
                    }

                    String listaReservas = "Reservas:\n";
                    for (int i = 0; i < reservas.size(); i++) {
                        listaReservas += (i + 1) + ". " + reservas.get(i).reservaInfo() + "\n";
                    }

                    int opcionReserva;
                    while (true) {
                        try {
                            opcionReserva = Integer.parseInt(JOptionPane.showInputDialog(listaReservas + "\nSeleccione la reserva a cancelar:")) - 1;
                            if (opcionReserva < 0 || opcionReserva >= reservas.size()) {
                                JOptionPane.showMessageDialog(null, " Opción inexistente.");
                                continue;
                            }
                            break;
                        } catch (Exception e) {
                            JOptionPane.showMessageDialog(null, "Ingrese un número válido.");
                        }
                    }

                    Reserva r = reservas.get(opcionReserva);
                    r.getSala().cancelarReserva(r.getNumAsientos());
                    reservas.remove(r);

                    JOptionPane.showMessageDialog(null, "Reserva cancelada.");

                    break;
                }

                case 5 : { // Mostrar reservas
                    if (reservas.isEmpty()) {
                        JOptionPane.showMessageDialog(null, " No hay reservas realizadas.");
                        break;
                    } else {
                        StringBuilder lista = new StringBuilder(" Reservas:\n\n");
                        for (Reserva r : reservas) {
                            lista.append(r.reservaInfo()).append("\n-------------------\n");
                        }
                        JOptionPane.showMessageDialog(null, lista.toString());
                    }
                    break;
                }

                case 6 : JOptionPane.showMessageDialog(null, " Saliendo...");
                break;

                default : JOptionPane.showMessageDialog(null, "Opción inválida.");
                break;
            }

        } while (opcion != 6);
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