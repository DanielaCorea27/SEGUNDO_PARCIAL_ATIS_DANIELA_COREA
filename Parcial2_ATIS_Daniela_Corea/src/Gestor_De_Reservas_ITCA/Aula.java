/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Gestor_De_Reservas_ITCA;

/**
 *
 * @author danie
 */
public class Aula {

    private int id_Aula;
    private String nombre_Aula;
    private TipoDeAula tipo_Aula;
    private int cantidad_Aula;

    public Aula(int id_Aula, String nombre_Aula, TipoDeAula tipo_Aula, int cantidad_Aula) {
        this.id_Aula = id_Aula;
        this.nombre_Aula = nombre_Aula;
        this.tipo_Aula = tipo_Aula;
        this.cantidad_Aula = cantidad_Aula;
    }
    //GETTERS Y LOS SETTERS
    public int getId_Aula() {
        return id_Aula;
    }

    public void setId_Aula(int id_Aula) {
        this.id_Aula = id_Aula;
    }

    public String getNombre_Aula() {
        return nombre_Aula;
    }

    public void setNombre_Aula(String nombre_Aula) {
        this.nombre_Aula = nombre_Aula;
    }

    public TipoDeAula getTipo_Aula() {
        return tipo_Aula;
    }

    public void setTipo_Aula(TipoDeAula tipo_Aula) {
        this.tipo_Aula = tipo_Aula;
    }

    public int getCantidad_Aula() {
        return cantidad_Aula;
    }

    public void setCantidad_Aula(int cantidad_Aula) {
        this.cantidad_Aula = cantidad_Aula;
    }
    
    @Override
    public String toString() {
        return "\nAula:" + "ID = " + id_Aula + ", NOMBRE = " + nombre_Aula + ", TIPO = " + tipo_Aula + ", CAPACIDAD = " + cantidad_Aula;
    }
}
