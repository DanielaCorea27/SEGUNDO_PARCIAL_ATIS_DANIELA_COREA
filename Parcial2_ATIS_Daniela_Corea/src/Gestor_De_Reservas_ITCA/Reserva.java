/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Gestor_De_Reservas_ITCA;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Duration;

/**
 *
 * @author danie
 */
public abstract class Reserva implements Validacion{
    //protected por que es una clase abstracta
    
    protected int id_Reserva;
    protected Aula aula_Reserva;
    protected String responsable_Reserva;
    protected LocalDate fecha_Reserva;
    protected LocalTime horaInicio_Reserva;
    protected LocalTime horaFin_Reserva;
    protected String estado_Reserva;

    public Reserva(int id_Reserva, Aula aula_Reserva, String responsable_Reserva, LocalDate fecha_Reserva, LocalTime horaInicio_Reserva, LocalTime horaFin_Reserva, String estado_Reserva) {
        this.id_Reserva = id_Reserva;
        this.aula_Reserva = aula_Reserva;
        this.responsable_Reserva = responsable_Reserva;
        this.fecha_Reserva = fecha_Reserva;
        this.horaInicio_Reserva = horaInicio_Reserva;
        this.horaFin_Reserva = horaFin_Reserva;
        this.estado_Reserva = estado_Reserva;
    }

    public int getId_Reserva() {
        return id_Reserva;
    }

    public void setId_Reserva(int id_Reserva) {
        this.id_Reserva = id_Reserva;
    }

    public Aula getAula_Reserva() {
        return aula_Reserva;
    }

    public void setAula_Reserva(Aula aula_Reserva) {
        this.aula_Reserva = aula_Reserva;
    }

    public String getResponsable_Reserva() {
        return responsable_Reserva;
    }

    public void setResponsable_Reserva(String responsable_Reserva) {
        this.responsable_Reserva = responsable_Reserva;
    }

    public LocalDate getFecha_Reserva() {
        return fecha_Reserva;
    }

    public void setFecha_Reserva(LocalDate fecha_Reserva) {
        this.fecha_Reserva = fecha_Reserva;
    }

    public LocalTime getHoraInicio_Reserva() {
        return horaInicio_Reserva;
    }

    public void setHoraInicio_Reserva(LocalTime horaInicio_Reserva) {
        this.horaInicio_Reserva = horaInicio_Reserva;
    }

    public LocalTime getHoraFin_Reserva() {
        return horaFin_Reserva;
    }

    public void setHoraFin_Reserva(LocalTime horaFin_Reserva) {
        this.horaFin_Reserva = horaFin_Reserva;
    }

    public String getEstado_Reserva() {
        return estado_Reserva;
    }

    public void setEstado_Reserva(String estado_Reserva) {
        this.estado_Reserva = estado_Reserva;
    }
    
    //Las horas de duracion de la reserva se calcula
    public long DuracionReservaEnHoras() {
        return Duration.between(horaInicio_Reserva, horaFin_Reserva).toHours();
    }
    
    @Override
    public String toString() {
        return "Reserva: " + "ID = " + id_Reserva + ", AULA = " + aula_Reserva.getNombre_Aula() + ", RESPONSABLE = " + responsable_Reserva + ", FECHA = " + fecha_Reserva + ", HORA INICIO = " + horaInicio_Reserva + ", HORA FIN = " + horaFin_Reserva + ", ESTADO DE RESERVA = " + estado_Reserva;
    }
}
