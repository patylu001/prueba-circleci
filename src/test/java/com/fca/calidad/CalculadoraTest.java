package com.fca.calidad;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CalculadoraTest {

    private Calculadora calculadora;

    @BeforeEach
    void setUp() {
        calculadora = new Calculadora();
    }

    @Test
    void sumaNumerosPositivos() {
        double resultado = calculadora.suma(5.0, 3.0);
        assertEquals(8.0, resultado, 0.0001);
        assertEquals(81.0, calculadora.resultado, 0.0001);
    }

    @Test
    void sumaConNegativosYDecimales() {
        double resultado = calculadora.suma(-2.5, 4.0);
        assertEquals(1.5, resultado, 0.0001);
    }

    @Test
    void restaNumerosPositivos() {
        double resultado = calculadora.resta(10.0, 4.0);
        assertEquals(6.0, resultado, 0.0001);
        assertEquals(6.0, calculadora.resultado, 0.0001);
    }

    @Test
    void restaConResultadoNegativo() {
        double resultado = calculadora.resta(3.0, 7.5);
        assertEquals(-4.5, resultado, 0.0001);
    }

    @Test
    void multiplicaNumeros() {
        double resultado = calculadora.multiplica(4.0, 2.5);
        assertEquals(10.0, resultado, 0.0001);
        assertEquals(10.0, calculadora.resultado, 0.0001);
    }

    @Test
    void multiplicaPorCeroYNegativos() {
        assertEquals(0.0, calculadora.multiplica(5.0, 0.0), 0.0001);
        assertEquals(-12.0, calculadora.multiplica(-3.0, 4.0), 0.0001);
    }

    @Test
    void divideNumeros() {
        double resultado = calculadora.divide(10.0, 2.0);
        assertEquals(5.0, resultado, 0.0001);
        assertEquals(5.0, calculadora.resultado, 0.0001);
    }

    @Test
    void divideConDecimales() {
        double resultado = calculadora.divide(7.0, 2.0);
        assertEquals(3.5, resultado, 0.0001);
    }

    @Test
    void divideEntreCeroDevuelveInfinitoONaN() {
        assertEquals(Double.POSITIVE_INFINITY, calculadora.divide(10.0, 0.0));
        assertEquals(Double.NEGATIVE_INFINITY, calculadora.divide(-10.0, 0.0));
        assertTrue(Double.isNaN(calculadora.divide(0.0, 0.0)));
    }
}
