/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.problemas1_2; // <--- Verifica que este sea tu paquete

import java.util.Scanner;

public class MainVenta {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- VENTA DE BOLETOS ---");
        
        // 1. Entrada de datos
        System.out.println("Ingrese el precio de cada boleto: ");
        double precioIngresado = scanner.nextDouble();

        System.out.println("Ingrese la cantidad de boletos a comprar: ");
        int cantidadIngresada = scanner.nextInt();

        // 2. Creación del objeto (Instanciamos la clase Venta)
        Venta nuevaVenta = new Venta(precioIngresado, cantidadIngresada);

        // 3. Ejecución de la lógica
        nuevaVenta.imprimirRecibo();
    }
}