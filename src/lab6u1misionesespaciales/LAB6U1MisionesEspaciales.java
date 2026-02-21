/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab6u1misionesespaciales;

import java.util.ArrayList;

/**
 *
 * @author EmiR
 */
public class LAB6U1MisionesEspaciales {

    /**
     * Clase principal que ejecuta el programa de misiones espaciales.
     * Aquí se crean distintas misiones, se almacenan en una lista
     * y se ejecutan sus acciones principales.
     */
    public static void main(String[] args) {
        
        // Lista que almacenará todas las misiones espaciales
        ArrayList<MisionEspacial> misiones = new ArrayList<>();

        // Creación de diferentes tipos de misiones
        misiones.add(new MisionExploracion("TerraNova", 120, 1500, "Pandora", 3));
        misiones.add(new MisionColonizacion("Colonia Lunar", 60, 300000, "Luna", 50));
        misiones.add(new MisionInvestigacion("Operacion Jupiter", 80, 850000, "Jupiter", 10, 5));

        // Recorrido de la lista para ejecutar las acciones de cada misión
        for (MisionEspacial m : misiones) {
            
            // Inicia la misión
            m.iniciarMision();
            
            // Calcula el costo de operación
            m.calcularCostoOperacion();
            
            // Muestra los detalles de la misión
            m.mostrarDetalle();
            
            // Finaliza la misión
            m.finalizarMision();
            
            // Separador visual entre misiones
            System.out.println("---------------------");
        }
    }
}

