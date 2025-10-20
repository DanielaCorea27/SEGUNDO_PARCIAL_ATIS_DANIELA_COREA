/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Gestor_De_Reservas_ITCA;
import java.io.PrintWriter;
import java.io.*;
import java.util.ArrayList;
/**
 *
 * @author danie
 */
public class GuardarReporte {
    public static void guardarReporte(String nombreArchivo, ArrayList<String> lineas) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(nombreArchivo))) {
            for (String linea : lineas) writer.println(linea);
            System.out.println("Se guardo el archivo: " + nombreArchivo);
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
