/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package mx.itson.listas.ui;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 *
 * @author capri
 */
public class ListasS {

    public static void main(String[] args) {
        // Generar una lista de 10 números al azar del 1 al 100
        List<Integer> numeros = generarNumerosAleatorios(10, 1, 100);
        System.out.println("Lista de numeros generados: " + numeros);

        // Calcular y mostrar el promedio
        double promedio = calcularPromedio(numeros);
        System.out.println("Promedio de los numeros: " + promedio);

        // Calcular y mostrar la cantidad de números primos
        long cantidadPrimos = contarPrimos(numeros);
        System.out.println("Cantidad de numeros primos: " + cantidadPrimos);

        // Calcular y mostrar la cantidad de números pares
        long cantidadPares = contarPares(numeros);
        System.out.println("Cantidad de numeros pares: " + cantidadPares);

        // Encontrar y mostrar el número mayor
        int numeroMayor = encontrarNumeroMayor(numeros);
        System.out.println("Numero mayor: " + numeroMayor);

        // Encontrar y mostrar el número menor
        int numeroMenor = encontrarNumeroMenor(numeros);
        System.out.println("Numero menor: " + numeroMenor);
    }

    /**
     * Genera una lista de números enteros aleatorios.
     *
     * @param cantidad La cantidad de números a generar.
     * @param min El valor mínimo (inclusive).
     * @param max El valor máximo (inclusive).
     * @return Una lista de números aleatorios.
     */
    public static List<Integer> generarNumerosAleatorios(int cantidad, int min, int max) {
        Random rand = new Random();
        List<Integer> numeros = new ArrayList<>();
        for (int i = 0; i < cantidad; i++) {
            numeros.add(rand.nextInt(max - min + 1) + min);
        }
        return numeros;
    }

    /**
     * Calcula el promedio de una lista de números.
     *
     * @param numeros La lista de números.
     * @return El promedio de los números.
     */
    public static double calcularPromedio(List<Integer> numeros) {
        return numeros.stream()
                      .mapToDouble(Integer::doubleValue)
                      .average()
                      .orElse(0.0);
    }

    /**
     * Cuenta la cantidad de números primos en una lista.
     *
     * @param numeros La lista de números.
     * @return La cantidad de números primos.
     */
    public static long contarPrimos(List<Integer> numeros) {
        return numeros.stream()
                      .filter(ListasS::esPrimo)
                      .count();
    }

    /**
     * Verifica si un número es primo.
     *
     * @param numero El número a verificar.
     * @return true si es primo, false en caso contrario.
     */
    public static boolean esPrimo(int numero) {
        if (numero <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(numero); i++) {
            if (numero % i == 0) {
                return false;
            }
        }
        return true;
    }

    /**
     * Cuenta la cantidad de números pares en una lista.
     *
     * @param numeros La lista de números.
     * @return La cantidad de números pares.
     */
    public static long contarPares(List<Integer> numeros) {
        return numeros.stream()
                      .filter(n -> n % 2 == 0)
                      .count();
    }

    /**
     * Encuentra el número mayor en una lista.
     *
     * @param numeros La lista de números.
     * @return El número mayor.
     */
    public static int encontrarNumeroMayor(List<Integer> numeros) {
        return Collections.max(numeros);
    }

    /**
     * Encuentra el número menor en una lista.
     *
     * @param numeros La lista de números.
     * @return El número menor.
     */
    public static int encontrarNumeroMenor(List<Integer> numeros) {
        return Collections.min(numeros);
    }
}
