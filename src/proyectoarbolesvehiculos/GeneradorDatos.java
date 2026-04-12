/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectoarbolesvehiculos;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.util.Random;

public class GeneradorDatos {

    public static void generarArchivo(String ruta, int cantidad) {

        String[] marcas = {"HONDA", "TOYOTA", "MAZDA", "NISSAN", "KIA"};
        String[] colores = {"BLANCO", "NEGRO", "ROJO", "AZUL", "GRIS"};

        Random random = new Random();

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ruta))) {

            for (int i = 1; i <= cantidad; i++) {

                String placa = "P" + (100 + random.nextInt(900)) + (char)(65 + random.nextInt(26)) + (char)(65 + random.nextInt(26));
                String marca = marcas[random.nextInt(marcas.length)];
                String modelo = "MODELO" + i;
                int anio = 2015 + random.nextInt(10);
                String color = colores[random.nextInt(colores.length)];
                int motor = 1200 + random.nextInt(2000);
                int puertas = 2 + random.nextInt(3);
                String vin = String.valueOf(1000000000L + Math.abs(random.nextLong() % 9000000000L));

                bw.write(placa + "," + marca + "," + modelo + "," + anio + "," +
                         color + "," + motor + "," + puertas + "," + vin);
                bw.newLine();
            }

            System.out.println("Archivo generado con " + cantidad + " registros.");

        } catch (Exception e) {
            System.out.println("Error generando archivo: " + e.getMessage());
        }
    }
}