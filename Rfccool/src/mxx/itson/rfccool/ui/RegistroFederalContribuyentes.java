/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mxx.itson.rfccool.ui;

import java.util.Scanner;

/**
 *
 * @author capri
 */
public class RegistroFederalContribuyentes {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        // Pedir la información del usuario
        System.out.println("--- Generador de RFC ---");
        System.out.print("Ingrese su Apellido Paterno: ");
        String apellidoPaterno = scan.nextLine().toUpperCase().trim();

        System.out.print("Ingrese su Apellido Materno: ");
        String apellidoMaterno = scan.nextLine().toUpperCase().trim();

        System.out.print("Ingrese su Primer Nombre: ");
        String primerNombre = scan.nextLine().toUpperCase().trim();

        System.out.print("Ingrese su Año de Nacimiento (ej. 1991): ");
        String anio = scan.nextLine().trim();

        System.out.print("Ingrese su Mes de Nacimiento (ej. 4): ");
        String mes = scan.nextLine().trim();

        System.out.print("Ingrese su Día de Nacimiento (ej. 7): ");
        String dia = scan.nextLine().trim();

        // Generar el RFC
        String rfc = generarRFC(apellidoPaterno, apellidoMaterno, primerNombre, anio, mes, dia);

        // Imprimir el resultado
        System.out.println("\nSu RFC (primeras dos secciones) es: " + rfc);

        scan.close();
    }

    public static String generarRFC(String apPaterno, String apMaterno, String nombre, String anio, String mes, String dia) {
        // Primera letra del Apellido Paterno y la primera vocal
        char inicialPaterno = apPaterno.charAt(0);
        char vocalPaterno = ' ';
        for (char c : apPaterno.toCharArray()) {
            if ("AEIOU".indexOf(c) != -1) {
                vocalPaterno = c;
                break;
            }
        }

        // Primera letra del Apellido Materno
        char inicialMaterno = 'X';
        if (!apMaterno.isEmpty()) {
            inicialMaterno = apMaterno.charAt(0);
        }

        // Primera letra del Primer Nombre
        char inicialNombre = nombre.charAt(0);

        // Formatear la fecha de nacimiento (AA_MM_DD)
        String anioCorto = anio.substring(2);
        String mesFormateado = String.format("%02d", Integer.parseInt(mes));
        String diaFormateado = String.format("%02d", Integer.parseInt(dia));

        // Unir todas las partes para formar el RFC
        return "" + inicialPaterno + vocalPaterno + inicialMaterno + inicialNombre + anioCorto + mesFormateado + diaFormateado;
    }
}

