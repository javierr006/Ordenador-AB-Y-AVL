/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectoarbolesvehiculos;

import java.util.ArrayList;
import java.util.List;

public class ArbolBST {

    private NodoBST raiz;

    public ArbolBST() {
        raiz = null;
    }

    // Método público para insertar un vehículo
    public void insertar(Vehiculos dato) {
        raiz = insertarRecursivo(raiz, dato);
    }

    // Inserción normal de un árbol binario de búsqueda
    private NodoBST insertarRecursivo(NodoBST actual, Vehiculos dato) {
        // Si el espacio está libre, aquí se crea el nodo
        if (actual == null) {
            return new NodoBST(dato);
        }

        // Si el dato es menor, va a la izquierda
        if (dato.compareTo(actual.dato) < 0) {
            actual.izquierdo = insertarRecursivo(actual.izquierdo, dato);
        }
        // Si es mayor, va a la derecha
        else if (dato.compareTo(actual.dato) > 0) {
            actual.derecho = insertarRecursivo(actual.derecho, dato);
        }

        // Si es igual no se inserta, así evitamos duplicados por placa
        return actual;
    }

    // Devuelve una lista con los datos ya ordenados
    public List<Vehiculos> inOrden() {
        List<Vehiculos> lista = new ArrayList<>();
        recorridoInOrden(raiz, lista);
        return lista;
    }

    // El recorrido inorden en BST devuelve los datos ordenados
    private void recorridoInOrden(NodoBST nodo, List<Vehiculos> lista) {
        if (nodo != null) {
            recorridoInOrden(nodo.izquierdo, lista);
            lista.add(nodo.dato);
            recorridoInOrden(nodo.derecho, lista);
        }
    }
}
