/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller2;

/**
 *
 * @author PC
 */
public class EstudiantePorCreditos extends Estudiante {
    private int creditosInscritos;

    public EstudiantePorCreditos(String nombres, String apellidos, String documento, String direccion, String telefono, String carrera, int semestre, int creditosInscritos) {
        super(nombres, apellidos, documento, direccion, telefono, carrera, semestre);
        this.creditosInscritos = creditosInscritos;
    }

    // Sobrescritura del método con RETURN (Polimorfismo para cálculo de créditos)
    @Override
    public double calcularCostoMatricula() {
        double costoPorCredito = 0;
        
        if (semestre >= 1 && semestre <= 3) {
            costoPorCredito = 20.0;
        } else if (semestre >= 4 && semestre <= 6) {
            costoPorCredito = 25.0;
        } else {
            costoPorCredito = 30.0;
        }
        
        return creditosInscritos * costoPorCredito;
    }

    @Override
    public void imprimirRecibo() {
        super.imprimirRecibo();
        System.out.println("MODALIDAD: Regular Especial (Por Creditos / Materias Aplazadas)");
        System.out.println("CREDITOS EVALUADOS: " + creditosInscritos);
        System.out.println("--------------------------------------------------");
        System.out.printf("TOTAL A PAGAR: $%.2f USD\n", calcularCostoMatricula());
        System.out.println("==================================================");
    }
}
