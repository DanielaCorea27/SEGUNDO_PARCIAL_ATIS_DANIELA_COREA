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
public class ReservaPorEvento extends Reserva{
    private TipoDeEvento tipoDelEvento;

    public ReservaPorEvento(TipoDeEvento tipoDelEvento, int id_Reserva, Aula aula_Reserva, String responsable_Reserva, LocalDate fecha_Reserva, LocalTime horaInicio_Reserva, LocalTime horaFin_Reserva, String estado_Reserva) {
        super(id_Reserva, aula_Reserva, responsable_Reserva, fecha_Reserva, horaInicio_Reserva, horaFin_Reserva, estado_Reserva);
        this.tipoDelEvento = tipoDelEvento;
    }
    
    @Override
     public boolean validar() throws ReservaConInvalidacion {
         long horasDeReserva = DuracionReservaEnHoras();
        if (horasDeReserva <= 0 || horasDeReserva > 8)
            throw new ReservaConInvalidacion("RESERVA INVALIDA: El evento segun el horario del ITCA solo puede durar hasta 8 horas");
        return true;
    }

    @Override
    public String toString() {
        return super.toString() + ", - Evento: " + tipoDelEvento;
    }
}
