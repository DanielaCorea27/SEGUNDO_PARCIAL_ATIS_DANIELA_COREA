/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Gestor_De_Reservas_ITCA;
import java.time.LocalDate;
import java.time.LocalTime;

/**
 *
 * @author danie
 */
public class ReservaPorPractica extends Reserva{
    private String espacioDelSalon;

    public ReservaPorPractica(String espacioDelSalon, int id_Reserva, Aula aula_Reserva, String responsable_Reserva, LocalDate fecha_Reserva, LocalTime horaInicio_Reserva, LocalTime horaFin_Reserva, String estado_Reserva) {
        super(id_Reserva, aula_Reserva, responsable_Reserva, fecha_Reserva, horaInicio_Reserva, horaFin_Reserva, estado_Reserva);
        this.espacioDelSalon = espacioDelSalon;
    }
    
    @Override
    public boolean validar() throws ReservaConInvalidacion {
        if (horaInicio_Reserva.isBefore(LocalTime.of(7,0)) ||
            horaFin_Reserva.isAfter(LocalTime.of(19,0)))
            throw new ReservaConInvalidacion("RESERVA INVALIDA: Solo se puede realizar entre el horario de 7:00 am y 7:00 pm en ITCA");
        return true;
    }

    @Override
    public String toString() {
        return super.toString() + " - Práctica: " + espacioDelSalon;
    }
}
