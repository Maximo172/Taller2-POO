/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller2;

/**
 *
 * @author PC
 */

// Voy a usar 'abstract' para que me sirva de plantilla y poder aplciar polimorfismo
public abstract class Estudiante {
    // Atributos protegidos para que las clases hijas puedan acceder a ellos y asi lograr una Encapsulación
    protected String nombres;
    protected String apellidos;
    protected String documento;
    protected String direccion;
    protected String telefono;
    protected String carrera;
    protected int semestre;

    // Constructor Padre
    public Estudiante(String nombres, String apellidos, String documento, String direccion, String telefono, String carrera, int semestre) {
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.documento = documento;
        this.direccion = direccion;
        this.telefono = telefono;
        this.carrera = carrera;
        this.semestre = semestre;
    }

    // Método abstracto con RETURN (Polimorfismo: cada hijo lo implemento a su modo)
    public abstract double calcularCostoMatricula();

    // Método VOID compartido mediante Herencia
    public void imprimirRecibo() {
        System.out.println("\n==================================================");
        System.out.println("          RECIBO DE INSCRIPCION Y MATRICULA       ");
        System.out.println("==================================================");
        System.out.println("DOCUMENTO: " + documento);
        System.out.println("ESTUDIANTE: " + nombres + " " + apellidos);
        System.out.println("DIRECCION: " + direccion + " | TEL: " + telefono);
        System.out.println("CARRERA: " + carrera);
        System.out.println("SEMESTRE: " + semestre + "°");
    }
}