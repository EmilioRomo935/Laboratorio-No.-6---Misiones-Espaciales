/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab6u1misionesespaciales;

/**
 * Clase abstracta que representa una misión espacial general.
 * Contiene los datos básicos de cualquier misión y métodos comunes.
 * Las clases hijas deberán implementar el cálculo de costo y mostrar detalles.
 * 
 * @author EmiR
 */
public abstract class MisionEspacial {

    // Atributos principales de la misión
    private String nombre;
    private int duracionDias;
    private int distanciaKm;
    private String destino;

    /**
     * Constructor que inicializa los datos de la misión.
     */
    public MisionEspacial(String nombre, int duracionDias, int distanciaKm, String destino) {
        this.nombre = nombre;
        this.duracionDias = duracionDias;
        this.distanciaKm = distanciaKm;
        this.destino = destino;
    }

    // Métodos getter y setter de los atributos

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getDuracionDias() {
        return duracionDias;
    }

    public void setDuracionDias(int duracionDias) {
        this.duracionDias = duracionDias;
    }

    public int getDistanciaKm() {
        return distanciaKm;
    }

    public void setDistanciaKm(int distanciaKm) {
        this.distanciaKm = distanciaKm;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    /**
     * Método abstracto para calcular el costo de la misión.
     * Cada tipo de misión definirá su propia forma de cálculo.
     */
    public abstract double calcularCostoOperacion();

    /**
     * Método abstracto para mostrar información de la misión.
     */
    public abstract void mostrarDetalle();

    /**
     * Inicia la misión mostrando un mensaje.
     */
    public void iniciarMision() {
        System.out.println("La mision " + nombre + " con destino a " + destino + " ha sido iniciada");
    }

    /**
     * Finaliza la misión mostrando un mensaje.
     */
    public void finalizarMision() {
        System.out.println("La mision " + nombre + " ha sido finalizada");
    }
}
