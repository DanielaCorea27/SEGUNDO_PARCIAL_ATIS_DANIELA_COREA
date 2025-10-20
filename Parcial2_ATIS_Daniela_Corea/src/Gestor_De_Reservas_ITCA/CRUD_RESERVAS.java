/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Gestor_De_Reservas_ITCA;

import java.util.stream.Collectors;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;
import java.time.LocalTime;

/**
 *
 * @author danie
 */
public class CRUD_RESERVAS {

    private ArrayList<Aula> aulas = new ArrayList<>();
    private ArrayList<Reserva> reservas = new ArrayList<>();
    private int idAula = 1, idReserva = 1;
    
    //CRUD DE AULA
    public void registrarAula(String nombre, TipoDeAula tipo, int capacidad) {
        aulas.add(new Aula(idAula++, nombre, tipo, capacidad));
        System.out.println("Se registro correctamente el aula.");
    }

    public void listarAulas() {
        for (Aula aula : aulas) {
            System.out.println(aula);
        }
    }

    public Aula buscarAulaPorId(int id) {
        return aulas.stream().filter(a -> a.getId_Aula() == id).findFirst().orElse(null);
    }

    public void modificarAula(int id, String nuevoNombre, int nuevaCapacidad) {
        Aula a = buscarAulaPorId(id);
        if (a != null) {
            a.setNombre_Aula(nuevoNombre);
            a.setCantidad_Aula(nuevaCapacidad);
            System.out.println("Se modifico correctamente el aula.");
        } else {
            System.out.println("No se encontro aula con ese ID.");
        }
    }
    
    //CRUD DE RESERVACIONES
    private boolean ConflictoHorario(Reserva nueva) {
        return reservas.stream().anyMatch(r ->
                r.getAula_Reserva().equals(nueva.getAula_Reserva()) &&
                r.getFecha_Reserva().equals(nueva.getFecha_Reserva()) &&
                r.getEstado_Reserva().equalsIgnoreCase("ACTIVA") &&
                (
                    nueva.getHoraInicio_Reserva().isBefore(r.getHoraFin_Reserva()) &&
                    nueva.getHoraFin_Reserva().isAfter(r.getHoraInicio_Reserva())
                )
        );
    }
    
    public void registrarReserva(Reserva r) {
        try {
            if (ConflictoHorario(r)) {
                System.out.println("Error: Conflicto de horario en el aula seleccionada.");
                return;
            }

            if (r.validar()) {
                r.setId_Reserva(idReserva++);
                reservas.add(r);
                System.out.println("Se registro la reservacion correctamente");
            }
        } catch (ReservaConInvalidacion e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Listar reservas
    public void listarReservas() {
        if (reservas.isEmpty()) {
            System.out.println("No hay reservas registradas.");
        } else {
            reservas.forEach(System.out::println);
        }
    }

    // Buscar por ID
    public Reserva buscarReservaPorId(int id) {
        return reservas.stream()
                .filter(r -> r.getId_Reserva() == id)
                .findFirst()
                .orElse(null);
    }

    // Modificar reserva
    public void modificarReserva(int id, String nuevoResponsable, LocalTime nuevaHoraInicio, LocalTime nuevaHoraFin) {
        Reserva r = buscarReservaPorId(id);
        if (r != null) {
            r.setResponsable_Reserva(nuevoResponsable);
            r.setHoraInicio_Reserva(nuevaHoraInicio);
            r.setHoraFin_Reserva(nuevaHoraFin);
            System.out.println("Se modifico correctamente la reservacion.");
        } else {
            System.out.println("No se encontró reservacion con ese ID.");
        }
    }

    // Cancelar reserva
    public void cancelarReserva(int id) {
        Reserva r = buscarReservaPorId(id);
        if (r != null && r.getEstado_Reserva().equalsIgnoreCase("ACTIVA")) {
            r.setEstado_Reserva("CANCELADA");
            System.out.println("Se cancelo la reservacion correctamente.");
        } else {
            System.out.println("No se encontró reservacion con ese ID.");
        }
    }

    // Buscar por texto en responsable
    public void buscarReservaPorResponsable(String texto) {
        List<Reserva> resultados = reservas.stream()
                .filter(r -> r.getResponsable_Reserva().toLowerCase().contains(texto.toLowerCase()))
                .collect(Collectors.toList());

        if (resultados.isEmpty()) {
            System.out.println("No hay reservaciones con ese responsable.");
        } else {
            resultados.forEach(System.out::println);
        }
    }

    //Los reportes pedidos
    public void reporteTop3Aulas() {
        System.out.println("\nREPORTE 1: Top 3 Aulas con más horas reservadas:");
        ArrayList<String> lineas = new ArrayList<>();

        List<Aula> top3 = aulas.stream()
                .sorted((a1, a2) -> Long.compare(horasTotales(a2), horasTotales(a1)))
                .limit(3)
                .collect(Collectors.toList());

        for (Aula a : top3) {
            String linea = a.getNombre_Aula() + " - " + horasTotales(a) + " horas";
            System.out.println(linea);
            lineas.add(linea);
        }

        GuardarReporte.guardarReporte("ReporteTop3.txt", lineas);
    }

    private long horasTotales(Aula aula) {
        return reservas.stream()
                .filter(r -> r.getAula_Reserva().equals(aula))
                .mapToLong(Reserva::DuracionReservaEnHoras)
                .sum();
    }

    public void reporteOcupacionTipoAula() {
        System.out.println("\nREPORTE 2: Ocupación por tipo de aula:");
        ArrayList<String> lineas = new ArrayList<>();

        for (TipoDeAula t : TipoDeAula.values()) {
            long count = reservas.stream().filter(r -> r.getAula_Reserva().getTipo_Aula() == t).count();
            String linea = t + ": " + count + " reservas";
            System.out.println(linea);
            lineas.add(linea);
        }

        GuardarReporte.guardarReporte("ReporteOcupacion.txt", lineas);
    }

    public void reporteDistribucionTipoReserva() {
        System.out.println("\nREPORTE 3: Distribución por tipo de reserva:");
        ArrayList<String> lineas = new ArrayList<>();

        long clases = reservas.stream().filter(r -> r instanceof ReservaPorClase).count();
        long eventos = reservas.stream().filter(r -> r instanceof ReservaPorEvento).count();
        long practicas = reservas.stream().filter(r -> r instanceof ReservaPorPractica).count();

        lineas.add("Clase: " + clases);
        lineas.add("Evento: " + eventos);
        lineas.add("Práctica: " + practicas);

        lineas.forEach(System.out::println);
        GuardarReporte.guardarReporte("ReporteDistribucion.txt", lineas);
    }
    
    public void estadosHistoricos() {
    LocalDate today = LocalDate.now();
    LocalTime ahora = LocalTime.now();

    for (Reserva r : reservas) {
        if (r.getEstado_Reserva().equalsIgnoreCase("ACTIVA")) {
            if (r.getFecha_Reserva().isBefore(today) ||
               (r.getFecha_Reserva().isEqual(today) && r.getHoraFin_Reserva().isBefore(ahora))) {
                r.setEstado_Reserva("HISTORICO");
            }
        }
    }
}

}