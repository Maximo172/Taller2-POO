/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller2_puntoc;

/**
 *
 * @author PC
 */
public class CuentaCorriente extends CuentaBancaria {

    public CuentaCorriente(String titular, String representante, int edad, double saldoInicial) {
        super(titular, representante, edad, saldoInicial, "Corriente");
    }

    @Override
    public void procesarComisionDeposito(double monto) {
        double comisionFija = 0;
        double porcentaje = 0;

        // Reglas de la imagen de depósitos escalonados
        if (monto < 500000) {
            comisionFija = 7000;
        } else if (monto >= 500000 && monto < 2000000) {
            comisionFija = 3000; // Tomando la corrección del pie de página de la imagen
            porcentaje = 0.01;   // 1%
        } else if (monto >= 2000000 && monto <= 10000000) {
            comisionFija = 2000;
            porcentaje = 0.005;  // 0.5%
        } else if (monto > 10000000 && monto <= 100000000) {
            porcentaje = 0.018;  // 1.8%
        } else {
            porcentaje = 0.02;   // 2% si es mayor a 100 millones
        }

        double cobroTotal = comisionFija + (monto * porcentaje);
        this.saldo -= cobroTotal;
        System.out.printf("Comision de deposito deducida: $%,.2f COP\n", cobroTotal);
    }

    @Override
    public void aplicarCierreMes() {
        // Cobro de tasa de mantenimiento del 1.5% mensual sobre el saldo actual
        double mantenimiento = this.saldo * 0.015;
        this.saldo -= mantenimiento;
        System.out.printf("Cierre Mes Corriente: Mantenimiento de -$%,.2f COP cobrado.\n", mantenimiento);
    }

    public void cobrarUsoCheque() {
        this.saldo -= 3000;
        System.out.println("Comision por cheque emitido: -$3,000 COP.");
    }
}
