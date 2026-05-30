/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller2;

/**
 *
 * @author PC
 */
// 'extends' aplica el pilar de la HERENCIA
public class EstudianteRegular extends Estudiante {

    public EstudianteRegular(String nombres, String apellidos, String documento, String direccion, String telefono, String carrera, int semestre) {
        super(nombres, apellidos, documento, direccion, telefono, carrera, semestre); // Llama al constructor padre
    }

    // Sobrescritura del método con RETURN para tener Polimorfismo
    @Override
    public double calcularCostoMatricula() {
        double precioBase = 1500.0;
        if (semestre >= 5) {
            return precioBase + (precioBase * 0.05); // Aumento del 5%
        }
        return precioBase;
    }

    // decido usar el metodo VOID extendido para personalizar el recibo
    @Override
    public void imprimirRecibo() {
        super.imprimirRecibo(); // Imprime los datos comunes del padre
        System.out.println("MODALIDAD: Curso Regular en Linea (Sin materias aplazadas)");
        System.out.println("--------------------------------------------------");
        System.out.printf("TOTAL A PAGAR: $%.2f USD\n", calcularCostoMatricula());
        System.out.println("==================================================");
    }
}
