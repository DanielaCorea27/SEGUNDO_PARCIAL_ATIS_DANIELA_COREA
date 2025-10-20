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
public class ReservaPorClase extends Reserva {

    private String nombreMateria;

    public ReservaPorClase(String nombreMateria, int id_Reserva, Aula aula_Reserva, String responsable_Reserva, LocalDate fecha_Reserva, LocalTime horaInicio_Reserva, LocalTime horaFin_Reserva, String estado_Reserva) {
        super(id_Reserva, aula_Reserva, responsable_Reserva, fecha_Reserva, horaInicio_Reserva, horaFin_Reserva, estado_Reserva);
        this.nombreMateria = nombreMateria;
    }
    
    @Override
     public boolean validar() throws ReservaConInvalidacion {
        if (!horaFin_Reserva.isAfter(horaInicio_Reserva))
            throw new ReservaConInvalidacion("RESERVA INVALIDA: Esta reserva es invalida porque la HORA FIN es antes que la HORA INICIO");
        return true;
    }
    
    @Override
    public String toString() {
        return super.toString() + ", - Clase: " + nombreMateria;
    }
}
