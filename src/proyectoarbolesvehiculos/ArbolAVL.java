/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectoarbolesvehiculos;

import java.util.ArrayList;
import java.util.List;

public class ArbolAVL {

    private NodoAVL raiz;

    public ArbolAVL() {
        raiz = null;
    }

    // Método público para insertar
    public void insertar(Vehiculos dato) {
        raiz = insertarRecursivo(raiz, dato);
    }

    // Devuelve la altura del nodo, si es null vale 0
    private int altura(NodoAVL nodo) {
        if (nodo == null) {
            return 0;
        }
        return nodo.altura;
    }

    // Obtiene el mayor entre dos números
    private int maximo(int a, int b) {
        return Math.max(a, b);
    }

    // Factor de balance: altura izquierda - altura derecha
    private int obtenerBalance(NodoAVL nodo) {
        if (nodo == null) {
            return 0;
        }
        return altura(nodo.izquierdo) - altura(nodo.derecho);
    }

    // Rotación simple a la derecha
    private NodoAVL rotacionDerecha(NodoAVL y) {
        NodoAVL x = y.izquierdo;
        NodoAVL t2 = x.derecho;

        x.derecho = y;
        y.izquierdo = t2;

        y.altura = maximo(altura(y.izquierdo), altura(y.derecho)) + 1;
        x.altura = maximo(altura(x.izquierdo), altura(x.derecho)) + 1;

        return x;
    }

    // Rotación simple a la izquierda
    private NodoAVL rotacionIzquierda(NodoAVL x) {
        NodoAVL y = x.derecho;
        NodoAVL t2 = y.izquierdo;

        y.izquierdo = x;
        x.derecho = t2;

        x.altura = maximo(altura(x.izquierdo), altura(x.derecho)) + 1;
        y.altura = maximo(altura(y.izquierdo), altura(y.derecho)) + 1;

        return y;
    }

    // Inserción AVL con balanceo
    private NodoAVL insertarRecursivo(NodoAVL nodo, Vehiculos dato) {
        // Inserción normal como en BST
        if (nodo == null) {
            return new NodoAVL(dato);
        }

        if (dato.compareTo(nodo.dato) < 0) {
            nodo.izquierdo = insertarRecursivo(nodo.izquierdo, dato);
        } else if (dato.compareTo(nodo.dato) > 0) {
            nodo.derecho = insertarRecursivo(nodo.derecho, dato);
        } else {
            // Si la placa ya existe, no se repite
            return nodo;
        }

        // Se actualiza la altura después de insertar
        nodo.altura = 1 + maximo(altura(nodo.izquierdo), altura(nodo.derecho));

        // Se calcula el balance del nodo
        int balance = obtenerBalance(nodo);

        // Caso Izquierda - Izquierda
        if (balance > 1 && dato.compareTo(nodo.izquierdo.dato) < 0) {
            return rotacionDerecha(nodo);
        }

        // Caso Derecha - Derecha
        if (balance < -1 && dato.compareTo(nodo.derecho.dato) > 0) {
            return rotacionIzquierda(nodo);
        }

        // Caso Izquierda - Derecha
        if (balance > 1 && dato.compareTo(nodo.izquierdo.dato) > 0) {
            nodo.izquierdo = rotacionIzquierda(nodo.izquierdo);
            return rotacionDerecha(nodo);
        }

        // Caso Derecha - Izquierda
        if (balance < -1 && dato.compareTo(nodo.derecho.dato) < 0) {
            nodo.derecho = rotacionDerecha(nodo.derecho);
            return rotacionIzquierda(nodo);
        }

        return nodo;
    }

    // Devuelve una lista ordenada por recorrido inorden
    public List<Vehiculos> inOrden() {
        List<Vehiculos> lista = new ArrayList<>();
        recorridoInOrden(raiz, lista);
        return lista;
    }

    private void recorridoInOrden(NodoAVL nodo, List<Vehiculos> lista) {
        if (nodo != null) {
            recorridoInOrden(nodo.izquierdo, lista);
            lista.add(nodo.dato);
            recorridoInOrden(nodo.derecho, lista);
        }
    }
}