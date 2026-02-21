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
 * Clase que representa una misión de investigación.
 * Hereda de MisionEspacial e implementa la interfaz Comunicable.
 * Incluye información sobre experimentos y científicos.
 */
public class MisionInvestigacion extends MisionEspacial implements Comunicable {

    // Campos que indican cantidad de experimentos y científicos
    private int experimentos;
    private int cientificos;

    // Constructor con los datos de la misión de investigación
    public MisionInvestigacion(String nombre, int experimentos, int cientificos, String destino, int duracionDias, int distanciaKm) {
        super(nombre, duracionDias, distanciaKm, destino);
        this.experimentos = experimentos;
        this.cientificos = cientificos;
    }

    // Getter y Setter de experimentos

    public int getExperimentos() {
        return experimentos;
    }

    public void setExperimentos(int experimentos) {
        this.experimentos = experimentos;
    }

    // Getter y Setter de científicos

    public int getCientificos() {
        return cientificos;
    }

    public void setCientificos(int cientificos) {
        this.cientificos = cientificos;
    }

    // Método que calcula el costo total de la misión según distancia, duración,
    // número de experimentos y científicos
    @Override
    public double calcularCostoOperacion() {
        return getDistanciaKm()* 100000
             + getDuracionDias() * 500000
             + getExperimentos() * 100000
             + getCientificos()* 10000;
    }

    // Método que muestra información básica de la misión y su costo
    @Override
    public void mostrarDetalle() {
        System.out.println("Mision Investigacion:  " + getNombre());
        System.out.println("Costo: $" + calcularCostoOperacion());
    }

    // Método de la interfaz Comunicable para transmitir datos
    @Override
    public String transmitirDatos() {
        return "Transmite datos";
    }
}
