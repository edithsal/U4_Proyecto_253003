/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import implementaciones.RegresionMinCuad;
import implementaciones.SolucionEcuaciones;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Edith Ramirez
 */
public class RegresionMinCuadTest {
       
private RegresionMinCuad regresion;

    
    static class SolucionEcuacionesMock extends SolucionEcuaciones {
        @Override
        public double[] gaussJordan(double[][] matriz) {
            int n = matriz.length;
            double[] result = new double[n];
            for (int i = 0; i < n; i++) {
                result[i] = i + 1.0; 
            }
            return result;
        }
    }

    @BeforeEach
    void setUp() {
        regresion = new RegresionMinCuad() {
            @Override
            public Resultado regresionLineal(double[][] puntos) {
                SolucionEcuaciones solver = new SolucionEcuacionesMock();
                double[][] matriz = new double[2][3];
                double[] a = solver.gaussJordan(matriz);
                return new Resultado(a, "mock");
            }

            @Override
            public Resultado regresionPolinomial(double[][] puntos, int grado) {
                SolucionEcuaciones solver = new SolucionEcuacionesMock();
                double[][] matriz = new double[grado + 1][grado + 2];
                double[] a = solver.gaussJordan(matriz);
                return new Resultado(a, "mock poly");
            }

            @Override
            public Resultado regresionLinealMultiple(double[][] puntos) {
                SolucionEcuaciones solver = new SolucionEcuacionesMock();
                double[][] matriz = new double[3][4];
                double[] a = solver.gaussJordan(matriz);
                return new Resultado(a, "mock multi");
            }
        };
    }

    @Test
    void testRegresionLinealThrowsExceptionSiHayMenosDeDosPuntos() {
        double[][] puntos = {{1, 2}};
        Exception e = assertThrows(IllegalArgumentException.class, () -> {
            new RegresionMinCuad().regresionLineal(puntos);
        });
        assertTrue(e.getMessage().contains("al menos 2 puntos"));
    }

    @Test
    void testDespliegaRecta() {
        double[] coef = {1.234567, 2.345678};
        String texto = regresion.despliegaRecta(coef);
        assertTrue(texto.contains("Regresion Lineal"));
        assertTrue(texto.contains("y = 1.234567 + 2.345678*x"));
    }

    @Test
    void testCreaSumatorias() {
        double[][] puntos = {{1, 2}, {2, 3}};
        double[] sx = new double[5];
        double[] sxy = new double[3];
        regresion.creaSumatorias(puntos, sx, sxy, 2);

        assertEquals(2, sx[0]); 
        assertTrue(sxy[1] > 0);
    }

    @Test
    void testCreaMatrizSumatorias() {
        double[] sx = {1, 2, 3, 4, 5};
        double[] sxy = {10, 20, 30};
        double[][] matriz = regresion.creaMatrizSumatorias(sx, sxy, 2);

        assertEquals(3, matriz.length);
        assertEquals(4, matriz[0].length);
        assertEquals(1, matriz[0][0]);
        assertEquals(10, matriz[0][3]);
    }

    @Test
    void testRegresionPolinomialLanzaExcepcionSiFaltanPuntos() {
        double[][] puntos = {{1, 2}};
        Exception e = assertThrows(IllegalArgumentException.class, () -> {
            new RegresionMinCuad().regresionPolinomial(puntos, 2);
        });
        assertTrue(e.getMessage().contains("al menos 3 puntos"));
    }

    @Test
    void testDespliegaPolinomio() {
        double[] coef = {1.0, 2.0, 3.0};
        String texto = regresion.despliegaPolinomio(coef);
        assertTrue(texto.contains("Regresion Polinomial"));
        assertTrue(texto.contains("y = 1.000000 + 2.000000*x^1 + 3.000000*x^2"));
    }

    @Test
    void testRegresionLinealMultipleLanzaExcepcionSiFaltanPuntos() {
        double[][] puntos = {{1, 2, 3}, {4, 5, 6}};
        Exception e = assertThrows(IllegalArgumentException.class, () -> {
            new RegresionMinCuad().regresionLinealMultiple(puntos);
        });
        assertTrue(e.getMessage().contains("al menos 3 puntos"));
    }

    @Test
    void testDespliegaFuncionLineal() {
        double[] coef = {1.0, 2.0, 3.0};
        String texto = regresion.despliegaFuncionLineal(coef);
        assertTrue(texto.contains("Funcion Lineal Multiple"));
        assertTrue(texto.contains("y = 1.000000 + 2.000000*x1 + 3.000000*x2"));
    }

    @Test
    void testResultadoObjeto() {
        RegresionMinCuad.Resultado r = new RegresionMinCuad.Resultado(new double[]{1.0, 2.0}, "pasos");
        assertEquals(2, r.coef.length);
        assertEquals("pasos", r.pasos);
    }
}