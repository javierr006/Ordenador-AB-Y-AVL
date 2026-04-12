/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyectoarbolesvehiculos;

import java.util.List;
import java.util.Scanner;

public class ProyectoArbolesVehiculos {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        
        System.out.println(" PROYECTO 1 - ORDENACION CON ARBOLES");

        
        // GENERADOR DE DATOS (
      
        
        //GeneradorDatos.generarArchivo("datos50k.txt", 50000);
        //GeneradorDatos.generarArchivo("datos300k.txt", 300000);
        //GeneradorDatos.generarArchivo("datos500k.txt", 500000);
        

        System.out.print("Ingrese la ruta del archivo de entrada: ");
        String rutaEntrada = sc.nextLine();


        // LECTURA DEL ARCHIVO
    
        long inicioLectura = System.nanoTime();
        List<Vehiculos> listaVehiculos = LectorArchivo.leerArchivo(rutaEntrada);
        long finLectura = System.nanoTime();

        if (listaVehiculos.isEmpty()) {
            System.out.println("No se encontraron registros en el archivo.");
            return;
        }

        System.out.println("Registros leídos: " + listaVehiculos.size());

        // ÁRBOL BINARIO (BST)
    
        ArbolBST arbolBST = new ArbolBST();

        long memoriaAntesBST = MedidorRendimiento.memoriaUsada();
        long inicioBST = System.nanoTime();

        // se insertan todos los registros
        for (Vehiculos v : listaVehiculos) {
            arbolBST.insertar(v);
        }

        // recorrido en orden para obtener lista ordenada
        List<Vehiculos> ordenBST = arbolBST.inOrden();

        long finBST = System.nanoTime();
        long memoriaDespuesBST = MedidorRendimiento.memoriaUsada();


        // ÁRBOL AVL

        ArbolAVL arbolAVL = new ArbolAVL();

        long memoriaAntesAVL = MedidorRendimiento.memoriaUsada();
        long inicioAVL = System.nanoTime();

        // inserción en AVL
        for (Vehiculos v : listaVehiculos) {
            arbolAVL.insertar(v);
        }

        // recorrido ordenado
        List<Vehiculos> ordenAVL = arbolAVL.inOrden();

        long finAVL = System.nanoTime();
        long memoriaDespuesAVL = MedidorRendimiento.memoriaUsada();

    
        // GENERAR ARCHIVOS DE SALIDA
 
        EscritorArchivo.escribirVehiculos(
                "SalidaAB.txt",
                ordenBST,
                "REGISTROS ORDENADOS - ARBOL BINARIO DE BUSQUEDA"
        );

        EscritorArchivo.escribirVehiculos(
                "SalidaAVL.txt",
                ordenAVL,
                "REGISTROS ORDENADOS - ARBOL AVL"
        );

        // CALCULO DE TIEMPOS Y MEMORIA
       
        double tiempoLectura = (finLectura - inicioLectura) / 1_000_000.0;
        double tiempoBST = (finBST - inicioBST) / 1_000_000.0;
        double tiempoAVL = (finAVL - inicioAVL) / 1_000_000.0;

        long memoriaBST = memoriaDespuesBST - memoriaAntesBST;
        long memoriaAVL = memoriaDespuesAVL - memoriaAntesAVL;

        StringBuilder reporte = new StringBuilder();

        reporte.append("REPORTE DE ESTADISTICAS\n");

        reporte.append("Cantidad de registros: ").append(listaVehiculos.size()).append("\n\n");

        reporte.append("LECTURA DEL ARCHIVO:\n");
        reporte.append("Tiempo: ").append(String.format("%.3f", tiempoLectura)).append(" ms\n\n");

        reporte.append("ARBOL BINARIO (BST):\n");
        reporte.append("Tiempo: ").append(String.format("%.3f", tiempoBST)).append(" ms\n");
        reporte.append("Memoria: ").append(String.format("%.3f", MedidorRendimiento.bytesAMegas(memoriaBST))).append(" MB\n\n");

        reporte.append("ARBOL AVL:\n");
        reporte.append("Tiempo: ").append(String.format("%.3f", tiempoAVL)).append(" ms\n");
        reporte.append("Memoria: ").append(String.format("%.3f", MedidorRendimiento.bytesAMegas(memoriaAVL))).append(" MB\n\n");

        reporte.append("CONCLUSION:\n");
        reporte.append("El arbol AVL mantiene mejor rendimiento en grandes volúmenes\n");
        reporte.append("debido a que se mantiene balanceado mediante rotaciones.\n");

        EscritorArchivo.escribirEstadisticas("Estadisticas.txt", reporte.toString());

        
        System.out.println("\nProceso finalizado correctamente.");
        System.out.println("Se generaron:");
        System.out.println("- SalidaAB.txt");
        System.out.println("- SalidaAVL.txt");
        System.out.println("- Estadisticas.txt");
    }
}