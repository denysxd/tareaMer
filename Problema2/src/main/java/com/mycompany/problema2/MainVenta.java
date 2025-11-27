/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.problema2;

/**
 *
 * @author USUARIO
 */
package com.mycompany.problema2; // <--- ESTA LINEA ES MUY IMPORTANTE

import java.util.Scanner;

public class MainVenta {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- ATENCIÓN EN CLÍNICA ---");

        // 1. Entrada de datos
        System.out.println("Ingrese la edad del paciente: ");
        int edadIngresada = scanner.nextInt();

        System.out.println("Ingrese la cantidad de atenciones: ");
        int cantidadIngresada = scanner.nextInt();

        // 2. Creación del objeto
        // Ahora sí encontrará la clase Consulta porque están en el mismo paquete
        Consulta nuevaConsulta = new Consulta(edadIngresada, cantidadIngresada);

        // 3. Ejecución
        nuevaConsulta.imprimirFactura();
    }
}