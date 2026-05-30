/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller2_puntob;

/**
 *
 * @author PC
 */
public class Barco {
    protected String matricula;
    protected double eslora;
    protected int anioFabricacion;

    public Barco(String matricula, double eslora, int anioFabricacion) {
        this.matricula = matricula;
        this.eslora = eslora;
        this.anioFabricacion = anioFabricacion;
    }

    // Método con RETURN para obtener información del barco para poder generar la Encapsulación
    public String getDatosBarco() {
        return "Matricula: " + matricula + " | Eslora: " + eslora + "m | Anio: " + anioFabricacion;
    }
}
