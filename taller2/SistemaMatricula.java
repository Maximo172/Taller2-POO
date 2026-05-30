/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller2;

/**
 *
 * @author PC
 */
import java.util.Scanner;

public class SistemaMatricula {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- SISTEMA DE GESTION DE MATRICULAS (CON POO AVANZADO) ---");
        
        System.out.println("Seleccione la carrera del estudiante:");
        System.out.println("1. Ingenieria de Sistemas");
        System.out.println("2. Ingenieria Civil");
        System.out.println("3. Administracion de Empresas");
        System.out.print("Opcion (1-3): ");
        int opcionCarrera = scanner.nextInt();
        scanner.nextLine(); 

        String carreraSeleccionada = (opcionCarrera == 1) ? "Ingenieria de Sistemas" : 
                                     (opcionCarrera == 2) ? "Ingenieria Civil" : "Administracion de Empresas";

        System.out.print("Ingrese Nombres: ");
        String nombres = scanner.nextLine();
        System.out.print("Ingrese Apellidos: ");
        String apellidos = scanner.nextLine();
        System.out.print("Ingrese Documento: ");
        String documento = scanner.nextLine();
        System.out.print("Ingrese Direccion: ");
        String direccion = scanner.nextLine();
        System.out.print("Ingrese Telefono: ");
        String telefono = scanner.nextLine();
        System.out.print("Ingrese Semestre: ");
        int semestre = scanner.nextInt();

        System.out.println("¿El estudiante realiza el curso en linea sin ninguna materia aplazada?");
        System.out.print("Escriba '1' para SI o '2' para NO: ");
        int condicion = scanner.nextInt();
        
        // Declaramos la variable basándonos en la superclase Padre (Polimorfismo)
        Estudiante alumno;

        if (condicion == 1) {
            // Instanciamos la clase hija Regular
            alumno = new EstudianteRegular(nombres, apellidos, documento, direccion, telefono, carreraSeleccionada, semestre);
        } else {
            System.out.print("Ingrese la cantidad total de creditos a inscribir: ");
            int creditos = scanner.nextInt();
            // Instanciamos la clase hija Por Créditos
            alumno = new EstudiantePorCreditos(nombres, apellidos, documento, direccion, telefono, carreraSeleccionada, semestre, creditos);
        }

        // Ejecución polimórfica del método VOID
        alumno.imprimirRecibo();

        scanner.close();
    }
}