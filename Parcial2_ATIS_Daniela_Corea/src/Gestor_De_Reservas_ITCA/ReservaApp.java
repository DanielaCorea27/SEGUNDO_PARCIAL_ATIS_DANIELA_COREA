/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Gestor_De_Reservas_ITCA;

import java.util.Scanner;
import java.time.LocalDate;
import java.time.LocalTime;

public class ReservaApp {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        CRUD_RESERVAS crud = new CRUD_RESERVAS();
        int opcion;

        do {
            System.out.println("\n===== MENÚ GESTOR DE RESERVAS DE ITCA =====");
            System.out.println("1. Registrar Aula");
            System.out.println("2. Listar Aulas");
            System.out.println("3. Modificar Aula");
            System.out.println("4. Registrar Reserva");
            System.out.println("5. Listar Reservas");
            System.out.println("6. Buscar Reserva por ID");
            System.out.println("7. Modificar Reserva");
            System.out.println("8. Cancelar Reserva");
            System.out.println("9. Buscar Reserva por Responsable");
            System.out.println("10. Reporte Top 3 Aulas");
            System.out.println("11. Reporte Ocupación por tipo de aula");
            System.out.println("12. Reporte Distribución por tipo de reserva");
            System.out.println("13. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = entrada.nextInt();
            entrada.nextLine();

            switch (opcion) {

                case 1:
                    System.out.print("Nombre: ");
                    String nombre = entrada.nextLine();
                    System.out.println("Tipo de aula:");
                    System.out.println("1. TEORICA");
                    System.out.println("2. LABORATORIO");
                    System.out.println("3. AUDITORIO");
                    System.out.print("Seleccione tipo: ");
                    int tipo = entrada.nextInt();
                    System.out.print("Capacidad: ");
                    int cant = entrada.nextInt();
                    crud.registrarAula(nombre, TipoDeAula.values()[tipo - 1], cant);
                    break;

                case 2:
                    crud.listarAulas();
                    break;

                case 3:
                    System.out.print("ID Aula: ");
                    int idAula = entrada.nextInt();
                    entrada.nextLine();
                    System.out.print("Nuevo nombre: ");
                    String nuevoNombre = entrada.nextLine();
                    System.out.print("Nueva capacidad: ");
                    int nuevaCapacidad = entrada.nextInt();
                    crud.modificarAula(idAula, nuevoNombre, nuevaCapacidad);
                    break;

                case 4:
                    System.out.print("ID Aula: ");
                    int id = entrada.nextInt();
                    entrada.nextLine();
                    Aula aula = crud.buscarAulaPorId(id);

                    if (aula == null) {
                        System.out.println("ID de aula no encontrado.");
                        break;
                    }

                    System.out.print("Responsable: ");
                    String responsable = entrada.nextLine();
                    System.out.print("Fecha (YYYY-MM-DD): ");
                    LocalDate fecha = LocalDate.parse(entrada.nextLine());
                    System.out.print("Hora inicio (HH:MM): ");
                    LocalTime horaInicio = LocalTime.parse(entrada.nextLine());
                    System.out.print("Hora fin (HH:MM): ");
                    LocalTime horaFin = LocalTime.parse(entrada.nextLine());

                    System.out.println("Tipo reserva:");
                    System.out.println("1. Clase");
                    System.out.println("2. Evento");
                    System.out.println("3. Práctica");
                    System.out.print("Seleccione tipo: ");
                    int tipoReserva = entrada.nextInt();
                    entrada.nextLine();

                    Reserva reserva = null;

                    switch (tipoReserva) {
                        case 1:
                            System.out.print("Materia: ");
                            String materia = entrada.nextLine();
                            reserva = new ReservaPorClase(materia, 0, aula, responsable, fecha, horaInicio, horaFin, "ACTIVA");
                            break;
                        case 2:
                            System.out.println("Tipo evento:");
                            System.out.println("1. CONFERENCIA");
                            System.out.println("2. TALLER");
                            System.out.println("3. REUNION");
                            System.out.print("Seleccione tipo: ");
                            int tipoEvento = entrada.nextInt();
                            entrada.nextLine();
                            reserva = new ReservaPorEvento(TipoDeEvento.values()[tipoEvento - 1], 0, aula, responsable, fecha, horaInicio, horaFin, "ACTIVA");
                            break;
                        case 3:
                            System.out.print("Área De Lab: ");
                            String area = entrada.nextLine();
                            reserva = new ReservaPorPractica(area, 0, aula, responsable, fecha, horaInicio, horaFin, "ACTIVA");
                            break;
                        default:
                            System.out.println("Reserva inválida.");
                            break;
                    }

                    if (reserva != null) crud.registrarReserva(reserva);
                    break;

                case 5:
                    crud.estadosHistoricos();
                    crud.listarReservas();
                    break;

                case 6:
                    System.out.print("ID de reserva: ");
                    int idBuscar = entrada.nextInt();
                    entrada.nextLine();
                    Reserva encontrada = crud.buscarReservaPorId(idBuscar);
                    System.out.println(encontrada != null ? encontrada : "ID de reservacion no encontrado.");
                    break;

                case 7:
                    System.out.print("ID de reserva a modificar: ");
                    int idMod = entrada.nextInt();
                    entrada.nextLine();
                    System.out.print("Nuevo responsable: ");
                    String nuevoResp = entrada.nextLine();
                    System.out.print("Nueva hora inicio (HH:MM): ");
                    LocalTime hi = LocalTime.parse(entrada.nextLine());
                    System.out.print("Nueva hora fin (HH:MM): ");
                    LocalTime hf = LocalTime.parse(entrada.nextLine());
                    crud.modificarReserva(idMod, nuevoResp, hi, hf);
                    break;

                case 8:
                    System.out.print("ID de reserva a cancelar: ");
                    int idCancelar = entrada.nextInt();
                    crud.cancelarReserva(idCancelar);
                    break;

                case 9:
                    System.out.print("Buscar por RESPONSABLE: ");
                    String texto = entrada.nextLine();
                    crud.buscarReservaPorResponsable(texto);
                    break;

                case 10:
                    crud.reporteTop3Aulas();
                    break;

                case 11:
                    crud.reporteOcupacionTipoAula();
                    break;

                case 12:
                    crud.reporteDistribucionTipoReserva();
                    break;

                case 13:
                    System.out.println("Adiosss vaquero, chao chaoo");
                    break;

                default:
                    System.out.println("Ingrese un número válido entre 1 y 13.");
                    break;
            }

        } while (opcion != 13);
    }
}