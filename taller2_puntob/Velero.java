/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller2_puntob;

/**
 *
 * @author PC
 */
public class Velero extends Barco {
    private int numeroMastiles;

    public Velero(String matricula, double eslora, int anioFabricacion, int numeroMastiles) {
        super(matricula, eslora, anioFabricacion); // Aqui llamo al constructor del Padre (Barco)
        this.numeroMastiles = numeroMastiles;
    }

    // Sobrescritura Polimórfica del método del padre
    @Override
    public String getDatosBarco() {
        return super.getDatosBarco() + " | Tipo: Velero (" + numeroMastiles + " mastiles)";
    }
}
