/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab6u1misionesespaciales;

/**
 * Clase que representa una misión de colonización.
 * Hereda de MisionEspacial e implementa la capacidad de autoreparación.
 * Incluye información sobre la cantidad de colonos transportados.
 * 
 * @author EmiR
 */
public class MisionColonizacion extends MisionEspacial implements Autoreparable {

    // Número de colonos que viajan en la misión
    private int numeroColonos;

    /**
     * Constructor que inicializa los datos de la misión
     * junto con el número de colonos.
     */
    public MisionColonizacion(String nombre, int duracionDias, int distanciaKm, String destino, int colones) {
        super(nombre, duracionDias, distanciaKm, destino);
        this.numeroColonos = colones;
    }

    // Obtiene el número de colonos
    public int getNumeroColonos() {
        return numeroColonos;
    }

    // Modifica el número de colonos
    public void setNumeroColonos(int numeroColonos) {
        this.numeroColonos = numeroColonos;
    }

    /**
     * Calcula el costo de operación de la misión
     * en función de la distancia, duración y colonos.
     */
    @Override
    public double calcularCostoOperacion() {
        return getDistanciaKm() * 100000
             + getDuracionDias() * 500000
             + getNumeroColonos() * 100000;
    }

    /**
     * Muestra en pantalla la información básica de la misión
     * junto con su costo total.
     */
    @Override
    public void mostrarDetalle() {
        System.out.println("Mision Colonizacion  " + getNombre());
        System.out.println("Costo: " + calcularCostoOperacion());
    }
    
    /**
     * Ejecuta el proceso de autoreparación de la misión.
     */
    @Override
    public String ejecutarAutoreparacion() {
        return "Efectua autoreparacion";
    }

}

