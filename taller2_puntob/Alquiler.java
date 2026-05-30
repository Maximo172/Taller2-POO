/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller2_puntob;

/**
 *
 * @author PC
 */
public class Alquiler {
    private String nombreCliente;
    private int cantidadClientes;
    private int diasOcupacion; // Simplificamos a los días ingresados
    private String posicionAmarre;
    private Barco barco; // Asociación: Un alquiler TIENE UN barco

    public Alquiler(String nombreCliente, int cantidadClientes, int diasOcupacion, String posicionAmarre, Barco barco) {
        this.nombreCliente = nombreCliente;
        this.cantidadClientes = cantidadClientes;
        this.diasOcupacion = diasOcupacion;
        this.posicionAmarre = posicionAmarre;
        this.barco = barco;
    }

    // Método con RETURN para calcular el valor total
    public double calcularValorAlquiler() {
        double valorBase = diasOcupacion * 25000.0;
        double impuestos = valorBase * 0.19; // Aplicamos un 19% estándar de IVA/impuestos
        return valorBase + impuestos;
    }

    // Método tipo VOID para imprimir el recibo detallado
    public void imprimirRecibo() {
        System.out.println("\n==================================================");
        System.out.println("          RECIBO DE ALQUILER DE AMARRE            ");
        System.out.println("==================================================");
        System.out.println("CLIENTE RESPONSABLE: " + nombreCliente);
        System.out.println("CANTIDAD DE CLIENTES ASOCIADOS: " + cantidadClientes);
        System.out.println("POSICION DEL AMARRE: " + posicionAmarre);
        System.out.println("DIAS DE OCUPACION: " + diasOcupacion);
        System.out.println("--------------------------------------------------");
        System.out.println("DATOS DEL BARCO OCUPANTE:");
        System.out.println(barco.getDatosBarco()); // Llama al método del objeto barco
        System.out.println("--------------------------------------------------");
        System.out.printf("VALOR BASE:       $%,.2f COP\n", (diasOcupacion * 25000.0));
        System.out.printf("IMPUESTOS (19%%):  $%,.2f COP\n", ((diasOcupacion * 25000.0) * 0.19));
        System.out.printf("TOTAL A PAGAR:    $%,.2f COP\n", calcularValorAlquiler());
        System.out.println("==================================================");
        System.out.println("Nota: Recuerde que usted puede alquilar multiples");
        System.out.println("amarres bajo este mismo registro de cliente.");
        System.out.println("==================================================");
    }
}
