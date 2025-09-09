package com.utilities;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UtilidadesMatematicasTest {

    private int numeroParValido;
    private int numeroImparValido;
    private int numeroNegativo;
    private int factorialValido;
    private int primoValido;
    private int primoInvalido;
    private int a, b;

    @BeforeEach
    void setUp() {
        numeroParValido = 4;
        numeroImparValido = 7;
        numeroNegativo = -5;
        factorialValido = 5; // 5! = 120
        primoValido = 13;
        primoInvalido = 1;
        a = 48;
        b = 18;
    }

    @Test
    @DisplayName("esPar: número par válido")
    void esPar_parValido() {
        assertTrue(UtilidadesMatematicas.esPar(numeroParValido));
    }

    @Test
    @DisplayName("esPar: número impar válido")
    void esPar_imparValido() {
        assertFalse(UtilidadesMatematicas.esPar(numeroImparValido));
    }

    @Test
    @DisplayName("esPar: negativo debe lanzar excepción")
    void esPar_negativoLanzaExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> UtilidadesMatematicas.esPar(numeroNegativo));
    }

    @Test
    @DisplayName("obtenerFactorial: valor positivo")
    void factorial_valorPositivo() {
        long resultado = UtilidadesMatematicas.obtenerFactorial(factorialValido);
        assertEquals(120, resultado);
    }

    @Test
    @DisplayName("obtenerFactorial: negativo lanza excepción")
    void factorial_negativoLanzaExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> UtilidadesMatematicas.obtenerFactorial(-1));
    }

    @Test
    @DisplayName("esPrimo: primo verdadero")
    void esPrimo_primoVerdadero() {
        assertTrue(UtilidadesMatematicas.esPrimo(primoValido));
    }

    @Test
    @DisplayName("esPrimo: no primo")
    void esPrimo_noPrimo() {
        assertFalse(UtilidadesMatematicas.esPrimo(primoInvalido));
    }

    @Test
    @DisplayName("obtenerMCD: ambos positivos")
    void mcd_ambosPositivos() {
        int result = UtilidadesMatematicas.obtenerMCD(a, b);
        assertEquals(6, result);
    }

    @Test
    @DisplayName("obtenerMCD: uno es cero")
    void mcd_cero() {
        assertEquals(18, UtilidadesMatematicas.obtenerMCD(0, 18));
        assertEquals(0, UtilidadesMatematicas.obtenerMCD(0, 0)); // definición explícita
    }
}

