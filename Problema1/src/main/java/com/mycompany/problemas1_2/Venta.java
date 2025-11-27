/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.problemas1_2;

/**
 *
 * @author USUARIO
 */
package com.mycompany.problemas1_2; // <--- Verifica que este sea tu paquete

public class Venta {
    // Atributos
    private double precioUnitario;
    private int cantidad;

    // Constructor: Recibe los datos
    public Venta(double precioUnitario, int cantidad) {
        this.precioUnitario = precioUnitario;
        this.cantidad = cantidad;
    }

    // Método privado para calcular el descuento
    private double calcularDescuento(double subtotal) {
        if (this.cantidad < 6) {
            return subtotal * 0.02; // 2% de descuento
        } else {
            return subtotal * 0.04; // 4% de descuento
        }
    }

    // Método público para mostrar los resultados
    public void imprimirRecibo() {
        double subtotal = this.precioUnitario * this.cantidad;
        double descuento = calcularDescuento(subtotal);
        double montoFinal = subtotal - descuento;

        System.out.println("---------------------------");
        System.out.println("Resultados:");
        System.out.println("Subtotal: S/." + subtotal);
        System.out.println("Descuento aplicado: S/." + descuento);
        System.out.println("MONTO A CANCELAR: S/." + montoFinal);
    }
}