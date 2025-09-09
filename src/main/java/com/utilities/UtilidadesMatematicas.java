package com.utilities;

public class UtilidadesMatematicas {

    // Es par: lanza excepción para números negativos, devuelve true si es par
    public static boolean esPar(int numero) {
        if (numero < 0) {
            throw new IllegalArgumentException("Número negativo no permitido: " + numero);
        }
        return numero % 2 == 0;
    }

    // Factorial: lanza excepción para negativos; 0! = 1
    public static long obtenerFactorial(int numero) {
        if (numero < 0) {
            throw new IllegalArgumentException("Factorial no definido para números negativos: " + numero);
        }
        if (numero == 0) {
            return 1;
        }
        long resultado = 1;
        for (int i = 2; i <= numero; i++) {
            resultado *= i;
        }
        return resultado;
    }

    // Es primo: explícitamente >1 y solo divisible por 1 y sí mismo
    public static boolean esPrimo(int numero) {
        if (numero <= 1) {
            return false;
        }
        if (numero == 2) {
            return true;
        }
        if (numero % 2 == 0) {
            return false;
        }
        int limite = (int) Math.sqrt(numero);
        for (int i = 3; i <= limite; i += 2) {
            if (numero % i == 0) {
                return false;
            }
        }
        return true;
    }

    // Máximo común divisor usando Euclides
    public static int obtenerMCD(int a, int b) {
        // Manejo de ceros
        if (a == 0 && b == 0) return 0;
        if (a == 0) return Math.abs(b);
        if (b == 0) return Math.abs(a);

        int x = Math.abs(a);
        int y = Math.abs(b);

        while (y != 0) {
            int r = x % y;
            x = y;
            y = r;
        }
        return x;
    }
}
