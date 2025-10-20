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
public interface Validacion {
    // Tipo de interface que obliga a las reservas a implementar su propia validación; lanza una excepción si es inválida.
    boolean validar() throws ReservaConInvalidacion;
}
