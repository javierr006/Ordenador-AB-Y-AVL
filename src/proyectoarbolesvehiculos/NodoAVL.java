/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectoarbolesvehiculos;

public class NodoAVL {

    // El nodo AVL además guarda la altura para calcular el balance
    Vehiculos dato;
    NodoAVL izquierdo;
    NodoAVL derecho;
    int altura;

    public NodoAVL(Vehiculos dato) {
        this.dato = dato;
        this.izquierdo = null;
        this.derecho = null;
        this.altura = 1;
    }
}