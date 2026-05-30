/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller2_puntob;

/**
 *
 * @author PC
 */
import java.util.Scanner;

public class SistemaPuerto {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- SISTEMA DE GESTION DE ALQUILERES - PUERTO ---");

        // 1. Capturar Datos del Cliente y Amarre
        System.out.print("Ingrese el nombre del cliente responsable: ");
        String nombre = scanner.nextLine();

        System.out.print("Ingrese la cantidad de clientes del grupo: ");
        int cantClientes = scanner.nextInt();
        
        System.out.print("Ingrese la cantidad de dias de ocupacion: ");
        int dias = scanner.nextInt();
        scanner.nextLine(); // Limpieza de buffer

        System.out.print("Ingrese la posicion del amarre (Ej: Sector A-14): ");
        String posicion = scanner.nextLine();

        // 2. Capturar Datos del Barco
        System.out.println("\n--- Datos de la Embarcacion ---");
        System.out.print("Ingrese la matricula del barco: ");
        String matricula = scanner.nextLine();

        System.out.print("Ingrese la eslora (largo en metros): ");
        double eslora = scanner.nextDouble();

        System.out.print("Ingrese el anio de fabricacion: ");
        int anio = scanner.nextInt();
        
        System.out.print("¿Es un velero? (1: SI / 2: NO): ");
        int tipoBarco = scanner.nextInt();

        Barco barcoOcupante;

        if (tipoBarco == 1) {
            System.out.print("Ingrese el numero de mastiles del velero: ");
            int mastiles = scanner.nextInt();
            // Instanciación por herencia y polimorfismo
            barcoOcupante = new Velero(matricula, eslora, anio, mastiles);
        } else {
            barcoOcupante = new Barco(matricula, eslora, anio);
        }

        // 3. Crear el objeto Alquiler y procesar la transacción
        Alquiler factura = new Alquiler(nombre, cantClientes, dias, posicion, barcoOcupante);

        // 4. Mostrar Recibo
        factura.imprimirRecibo();

        scanner.close();
    }
}