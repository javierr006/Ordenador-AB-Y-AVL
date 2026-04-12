/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectoarbolesvehiculos;

public class MedidorRendimiento {

    // Regresa la memoria usada actualmente en bytes
    public static long memoriaUsada() {
        Runtime runtime = Runtime.getRuntime();
        return runtime.totalMemory() - runtime.freeMemory();
    }

    // Convierte bytes a MB para que se entienda mejor en el reporte
    public static double bytesAMegas(long bytes) {
        return bytes / 1024.0 / 1024.0;
    }
}