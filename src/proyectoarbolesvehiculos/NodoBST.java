/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectoarbolesvehiculos;

public class NodoBST {

    // El nodo guarda un vehículo y sus referencias a hijos
    Vehiculos dato;
    NodoBST izquierdo;
    NodoBST derecho;

    public NodoBST(Vehiculos dato) {
        this.dato = dato;
        this.izquierdo = null;
        this.derecho = null;
    }
}