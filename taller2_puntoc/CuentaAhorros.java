/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller2_puntoc;

/**
 *
 * @author PC
 */
public class CuentaAhorros extends CuentaBancaria {

    public CuentaAhorros(String titular, String representante, int edad, double saldoInicial) {
        super(titular, representante, edad, saldoInicial, "Ahorros");
    }

    @Override
    public void aplicarCierreMes() {
        // Interés del 2.2% anual aplicado al cierre mensual (2.2% / 12 meses)
        double rendimientoMensual = this.saldo * (0.022 / 12);
        this.saldo += rendimientoMensual;
        System.out.printf("Cierre Mes Ahorros: Rendimiento +$%,.2f COP aplicado.\n", rendimientoMensual);
    }

    @Override
    public void procesarComisionDeposito(double montoDepositado) {
        // Las cuentas de ahorros no cobran comisión por depósito según la guía
    }
}