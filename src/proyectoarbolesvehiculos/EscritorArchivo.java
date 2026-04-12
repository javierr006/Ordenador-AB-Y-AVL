/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectoarbolesvehiculos;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.util.List;

public class EscritorArchivo {

    // Guarda una lista de vehículos en un txt
    public static void escribirVehiculos(String ruta, List<Vehiculos> lista, String titulo) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ruta))) {

            // Se escribe un encabezado para dejar claro qué estructura lo generó
            bw.write(titulo);
            bw.newLine();
            bw.write("--------------------------------------------------");
            bw.newLine();

            // Se escribe cada vehículo en una línea
            for (Vehiculos v : lista) {
                bw.write(v.toString());
                bw.newLine();
            }

            System.out.println("Archivo generado: " + ruta);

        } catch (Exception e) {
            System.out.println("Error al escribir archivo: " + e.getMessage());
        }
    }

    // Guarda el reporte de estadísticas
    public static void escribirEstadisticas(String ruta, String contenido) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ruta))) {
            bw.write(contenido);
            System.out.println("Archivo de estadísticas generado: " + ruta);
        } catch (Exception e) {
            System.out.println("Error al escribir estadísticas: " + e.getMessage());
        }
    }
} 