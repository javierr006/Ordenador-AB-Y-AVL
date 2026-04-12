/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectoarbolesvehiculos;

public class Vehiculos implements Comparable<Vehiculos> {

    // Datos básicos del vehículo tomados del archivo
    private String placa;
    private String marca;
    private String modelo;
    private int anio;
    private String color;
    private int motor;
    private int puertas;
    private String vin;

    // Constructor para guardar todos los campos del registro
    public Vehiculos(String placa, String marca, String modelo, int anio,
                     String color, int motor, int puertas, String vin) {
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.color = color;
        this.motor = motor;
        this.puertas = puertas;
        this.vin = vin;
    }

    // Getters por si luego querés mostrar o usar los datos por separado
    public String getPlaca() {
        return placa;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public int getAnio() {
        return anio;
    }

    public String getColor() {
        return color;
    }

    public int getMotor() {
        return motor;
    }

    public int getPuertas() {
        return puertas;
    }

    public String getVin() {
        return vin;
    }

    // Se comparan por placa para mantener el orden en los árboles
    @Override
    public int compareTo(Vehiculos otro) {
        return this.placa.compareTo(otro.placa);
    }

    // Deja el objeto otra vez en formato de línea para escribirlo al archivo
    @Override
    public String toString() {
        return placa + "," + marca + "," + modelo + "," + anio + ","
                + color + "," + motor + "," + puertas + "," + vin;
    }
}
