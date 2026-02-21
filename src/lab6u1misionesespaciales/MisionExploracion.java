/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab6u1misionesespaciales;

/**
 *
 * @author EmiR
 */
/**
 *
 * Clase que representa una misión de exploración.
 * Hereda de MisionEspacial e implementa comunicación y autoreparación.
 * Incluye un nivel de dificultad que afecta el costo de la misión.
 * 
 * @author HP
 */
public class MisionExploracion extends MisionEspacial implements Comunicable, Autoreparable {

    // Campo que indica el nivel de dificultad de la misión
    private int nivelDificultad;

    // Constructor con los datos de la misión y su nivel de dificultad
    public MisionExploracion(String nombre, int duracionDias, int distanciaKm, String destino, int nivelDificultad) {
        super(nombre, duracionDias, distanciaKm, destino);
        this.nivelDificultad = nivelDificultad;
    }

    // Getter y Setter del nivel de dificultad

    public int getNivelDificultad() {
        return nivelDificultad;
    }

    public void setNivelDificultad(int nivelDificultad) {
        this.nivelDificultad = nivelDificultad;
    }

    // Método que calcula el costo total de la operación según distancia, duración y dificultad
    @Override
    public double calcularCostoOperacion() {

        double costo = getDistanciaKm() * 100000 + getDuracionDias() * 500000;

        if (nivelDificultad == 1) {
            costo += 30000;
        } else if (nivelDificultad == 2) {
            costo += 50000;
        } else if (nivelDificultad == 3) {
            costo += 80000;
        }

        // Muestra el costo calculado
        System.out.println("Costo total de la mision: " + costo);
        return costo;
    }

    // Método que muestra los detalles de la misión
    @Override
    public void mostrarDetalle() {
        System.out.println("\nNombre de la mision: " + getNombre());
        System.out.println("Duracion en dias: " + getDuracionDias());
        System.out.println("Distancia en KM: " + getDistanciaKm());
        System.out.println("Destino: " + getDestino());
        System.out.println("Nivel de dificultad: " + nivelDificultad);
    }

    // Método de la interfaz Comunicable para transmitir datos
    @Override
    public String transmitirDatos() {
        return ("Transmite datos ");
    }

    // Método de la interfaz Autoreparable para ejecutar autoreparación
    @Override
    public String ejecutarAutoreparacion() {
        return "Efectua autoreparacion";
    }

}
