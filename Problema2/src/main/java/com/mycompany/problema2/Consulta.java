/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.problema2; // <--- ESTA LINEA ES MUY IMPORTANTE

public class Consulta {

    private int edad;
    private int cantidadAtenciones;


    public Consulta(int edad, int cantidadAtenciones) {
        this.edad = edad;
        this.cantidadAtenciones = cantidadAtenciones;
    }

 
    private double obtenerTarifa() {
        if (this.edad <= 17) {
            System.out.println("(Tarifa aplicada: Menor de 17 años - S/.80.00)");
            return 80.00;
        } else {
            System.out.println("(Tarifa aplicada: Adulto - S/.100.00)");
            return 100.00;
        }
    }

    
    public void imprimirFactura() {
        double costoUnitario = obtenerTarifa();
        double costoTotalBase = costoUnitario * this.cantidadAtenciones;
        double igv = costoTotalBase * 0.18;
        double montoFinal = costoTotalBase + igv;

        System.out.println("--------------------------------");
        System.out.println("Resultados:");
        System.out.println("Costo base por las " + this.cantidadAtenciones + " atenciones: S/." + costoTotalBase);
        System.out.println("IGV (18%): S/." + igv);
        System.out.println("MONTO FINAL A CANCELAR: S/." + montoFinal);
    }
}