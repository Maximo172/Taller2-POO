/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller2_puntoc;

/**
 *
 * @author PC
 */
public abstract class CuentaBancaria {
    protected String titular;
    protected String representante; // Por si es menor de edad
    protected int edad;
    protected double saldo;
    protected String tipoCuenta;

    public CuentaBancaria(String titular, String representante, int edad, double saldoInicial, String tipoCuenta) {
        this.titular = titular;
        this.representante = representante;
        this.edad = edad;
        this.saldo = saldoInicial;
        this.tipoCuenta = tipoCuenta;
    }

    // Métodos con RETURN para lograr Encapsulación y lógica
    public double getSaldo() {
        return this.saldo;
    }

    public void depositar(double monto) {
        if (monto > 0) {
            this.saldo += monto;
            System.out.printf("Deposito exitoso. Nuevo saldo: $%,.2f COP\n", this.saldo);
        }
    }

    public boolean retirar(double monto) {
        if (monto > 0 && this.saldo >= monto) {
            this.saldo -= monto;
            return true;
        }
        return false;
    }

    // Métodos abstractos para el Polimorfismo
    public abstract void aplicarCierreMes();
    public abstract void procesarComisionDeposito(double montoDepositado);
}
