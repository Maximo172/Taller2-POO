/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller2_puntoc;

/**
 *
 * @author PC
 */
import java.util.Scanner;

public class SistemaBanco {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CuentaBancaria cuenta = null; // Variable polimórfica
        int opcion = 0;

        do {
            System.out.println("\n--- SIMULADOR CAJERO Y SISTEMA BANCARIO ---");
            System.out.println("1. Apertura de Cuentas: Ahorro y Corriente");
            System.out.println("2. Transferencias (Simular Depositos)");
            System.out.println("3. Cajero Automatico (Retiros)");
            System.out.println("4. Cierre de mes (Estado de Cuenta)");
            System.out.println("5. Salir del Sistema");
            System.out.print("Seleccione una opcion: ");
            opcion = scanner.nextInt();
            scanner.nextLine(); 

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese Nombre del Cliente: ");
                    String nombre = scanner.nextLine();
                    System.out.print("Ingrese Apellidos del Cliente: ");
                    String apellido = scanner.nextLine();
                    System.out.print("Ingrese Edad: ");
                    int edad = scanner.nextInt();
                    scanner.nextLine();

                    String rep = "No aplica";
                    if (edad < 18) {
                        System.out.print("Cliente menor de edad. Ingrese nombre del Representante: ");
                        rep = scanner.nextLine();
                    }

                    System.out.println("Tipo de cuenta a abrir:\n1. Ahorros\n2. Corriente");
                    int tipo = scanner.nextInt();

                    System.out.print("Monto de apertura inicial: ");
                    double inicial = scanner.nextDouble();

                    if (tipo == 2 && inicial < 200000) {
                        System.out.println("Error: El monto minimo para cuenta corriente es $200,000 COP.");
                        break;
                    }

                    if (tipo == 1) {
                        cuenta = new CuentaAhorros(nombre + " " + apellido, rep, edad, inicial);
                    } else {
                        cuenta = new CuentaCorriente(nombre + " " + apellido, rep, edad, inicial);
                    }
                    System.out.println("¡Cuenta abierta con exito!");
                    break;

                case 2:
                    if (cuenta == null) {
                        System.out.println("Primero debe realizar la apertura de una cuenta (Opcion 1).");
                        break;
                    }
                    System.out.print("Ingrese el monto a depositar/transferir: ");
                    double montoDep = scanner.nextDouble();
                    cuenta.depositar(montoDep);
                    cuenta.procesarComisionDeposito(montoDep); // Polimorfismo en acción
                    break;

                case 3:
                    if (cuenta == null) {
                        System.out.println("Primero debe aperturar una cuenta.");
                        break;
                    }
                    System.out.println("Seleccione tipo de Cajero:\n1. Cajero del propio Banco\n2. Cajero de otro Banco");
                    int tipoCajero = scanner.nextInt();
                    System.out.print("Ingrese monto a retirar: ");
                    double montoRet = scanner.nextDouble();

                    double comisionCajero = (tipoCajero == 2) ? 4500 : 0;

                    if (cuenta.retirar(montoRet + comisionCajero)) {
                        System.out.println("Retiro exitoso.");
                        if (comisionCajero > 0) {
                            System.out.println("Comision de cajero externo aplicada: -$4,500 COP.");
                        }
                    } else {
                        System.out.println("Fondos insuficientes o monto invalido.");
                    }
                    break;

                case 4:
                    if (cuenta == null) {
                        System.out.println("No hay datos para procesar el cierre de mes.");
                        break;
                    }
                    System.out.println("\n=================================");
                    System.out.println("   ESTADO DE CUENTA - CIERRE MES ");
                    System.out.println("=================================");
                    System.out.println("Titular: " + cuenta.titular);
                    System.out.println("Representante: " + cuenta.representante);
                    System.out.println("Tipo Cuenta: " + cuenta.tipoCuenta);
                    System.out.printf("Saldo antes del cierre: $%,.2f COP\n", cuenta.getSaldo());
                    
                    cuenta.aplicarCierreMes(); // Ejecución Polimórfica
                    
                    System.out.printf("Saldo final neto: $%,.2f COP\n", cuenta.getSaldo());
                    System.out.println("=================================");
                    break;

                case 5:
                    System.out.println("Saliendo del simulador bancario...");
                    break;

                default:
                    System.out.println("Opcion no valida.");
            }
        } while (opcion != 5);

        scanner.close();
    }
}