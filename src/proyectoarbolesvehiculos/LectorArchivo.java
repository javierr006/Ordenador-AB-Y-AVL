/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectoarbolesvehiculos;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class LectorArchivo {

    // Lee el archivo línea por línea y arma la lista de vehículos
    public static List<Vehiculos> leerArchivo(String ruta) {
        List<Vehiculos> lista = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
            String linea;

            while ((linea = br.readLine()) != null) {
                // Si la línea viene vacía, mejor la saltamos
                if (linea.trim().isEmpty()) {
                    continue;
                }

                String[] partes = linea.split(",");

                // Se valida que realmente vengan los 8 campos
                if (partes.length == 8) {
                    String placa = partes[0].trim();
                    String marca = partes[1].trim();
                    String modelo = partes[2].trim();
                    int anio = Integer.parseInt(partes[3].trim());
                    String color = partes[4].trim();
                    int motor = Integer.parseInt(partes[5].trim());
                    int puertas = Integer.parseInt(partes[6].trim());
                    String vin = partes[7].trim();

                    Vehiculos vehiculo = new Vehiculos(
                            placa, marca, modelo, anio, color, motor, puertas, vin
                    );

                    lista.add(vehiculo);
                }
            }

        } catch (Exception e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }

        return lista;
    }
}