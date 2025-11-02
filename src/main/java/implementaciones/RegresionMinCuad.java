/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package implementaciones;

/**
 *
 * @author Edith Ramirez
 */
public class RegresionMinCuad {

    public static class Resultado {
        public double[] coef;
        public String pasos;
        public Resultado(double[] coef, String pasos) {
            this.coef = coef;
            this.pasos = pasos;
        }
    }

    public Resultado regresionLineal(double[][] puntos) throws IllegalArgumentException {
        if (puntos == null || puntos.length < 2) {
            throw new IllegalArgumentException("Se requieren al menos 2 puntos para regresion lineal");
        }

        int n = puntos.length;
        double sumX = 0.0, sumY = 0.0, sumX2 = 0.0, sumXY = 0.0;

        for (double[] p : puntos) {
            double x = p[0], y = p[1];
            sumX += x;
            sumY += y;
            sumX2 += x * x;
            sumXY += x * y;
        }

        double[][] matriz = new double[2][3];
        matriz[0][0] = n;
        matriz[0][1] = sumX;
        matriz[0][2] = sumY;
        matriz[1][0] = sumX;
        matriz[1][1] = sumX2;
        matriz[1][2] = sumXY;

        SolucionEcuaciones solver = new SolucionEcuaciones();
        double[] a = solver.gaussJordan(matriz);

        StringBuilder sb = new StringBuilder();
        sb.append("REGRESION LINEAL (y = a0 + a1 x)\n\n");
        sb.append(String.format("Numero de puntos (n) = %d\n\n", n));
        sb.append("Sumatorias calculadas:\n");
        sb.append(String.format("sum x  = %.4f\n", sumX));
        sb.append(String.format("sum y  = %.4f\n", sumY));
        sb.append(String.format("sum x^2= %.4f\n", sumX2));
        sb.append(String.format("sum x*y= %.4f\n\n", sumXY));

        sb.append("Matriz ampliada (ecuaciones normales):\n");
        sb.append(String.format("[ %d      %.4f | %.4f ]\n", n, sumX, sumY));
        sb.append(String.format("[ %.4f  %.4f | %.4f ]\n\n", sumX, sumX2, sumXY));

        sb.append("Resolviendo por Gauss-Jordan (resultado):\n");
        sb.append(String.format("a0 = %.4f\n", a[0]));
        sb.append(String.format("a1 = %.4f\n\n", a[1]));

        sb.append("Ecuacion final:\n");
        sb.append(String.format("y = %.4f + %.4fx\n", a[0], a[1]));

        return new Resultado(a, sb.toString());
    }

    public void creaSumatorias(double[][] puntos, double[] sx, double[] sxy, int grado) {
        int m = puntos.length;
        for (int k = 0; k <= 2 * grado; k++) {
            double s = 0.0;
            for (int i = 0; i < m; i++) {
                s += Math.pow(puntos[i][0], k);
            }
            sx[k] = s;
        }
        for (int k = 0; k <= grado; k++) {
            double s = 0.0;
            for (int i = 0; i < m; i++) {
                s += puntos[i][1] * Math.pow(puntos[i][0], k);
            }
            sxy[k] = s;
        }
    }

    public double[][] creaMatrizSumatorias(double[] sx, double[] sxy, int grado) {
        double[][] matriz = new double[grado + 1][grado + 2];
        for (int i = 0; i <= grado; i++) {
            for (int j = 0; j <= grado; j++) {
                matriz[i][j] = sx[i + j];
            }
            matriz[i][grado + 1] = sxy[i];
        }
        return matriz;
    }

    public Resultado regresionPolinomial(double[][] puntos, int grado) throws IllegalArgumentException {
        if (puntos == null || puntos.length < grado + 1) {
            throw new IllegalArgumentException(
                String.format("Se requieren al menos %d puntos para polinomio de grado %d", grado + 1, grado));
        }

        double[] sx = new double[2 * grado + 1];
        double[] sxy = new double[grado + 1];

        creaSumatorias(puntos, sx, sxy, grado);
        double[][] matriz = creaMatrizSumatorias(sx, sxy, grado);

        SolucionEcuaciones solver = new SolucionEcuaciones();
        double[] coef = solver.gaussJordan(matriz);

        StringBuilder sb = new StringBuilder();
        sb.append("REGRESION POLINOMIAL (grado ").append(grado).append(")\n\n");
        sb.append("Sumatorias sx (sum x^k):\n");
        for (int k = 0; k < sx.length; k++) {
            sb.append(String.format("sx[%d] = sum x^%d = %.4f\n", k, k, sx[k]));
        }
        sb.append("\nSumatorias sxy (sum y * x^k):\n");
        for (int k = 0; k < sxy.length; k++) {
            sb.append(String.format("sxy[%d] = sum y*x^%d = %.4f\n", k, k, sxy[k]));
        }
        sb.append("\nMatriz ampliada (ecuaciones normales):\n");

        for (int i = 0; i <= grado; i++) {
            sb.append("[ ");
            for (int j = 0; j <= grado; j++) {
                sb.append(String.format("%.4f  ", matriz[i][j]));
            }
            sb.append(String.format("| %.4f ]\n", matriz[i][grado + 1]));
        }

        sb.append("\nResolviendo el sistema por Gauss-Jordan (resultado):\n");
        for (int i = 0; i < coef.length; i++) {
            sb.append(String.format("a%d = %.4f\n", i, coef[i]));
        }

        sb.append("\nPolinomio final:\n");
        sb.append(despliegaPolinomio(coef));

        return new Resultado(coef, sb.toString());
    }


    public String despliegaPolinomio(double[] a) {
       StringBuilder sb = new StringBuilder();
       sb.append("Regresion Polinomial:\n\n");
       sb.append("y = ");
         for (int i = 0; i < a.length; i++) {
           if (i == 0) {
             sb.append(String.format("%.6f", a[i]));
           } else {
            sb.append(String.format(" + %.6f*x^%d", a[i], i));
        }
    }
        return sb.toString();
}


    public String despliegaRecta(double[] a) {
       StringBuilder sb = new StringBuilder();
       sb.append("Regresion Lineal:\n\n");
       sb.append(String.format("y = %.6f + %.6f*x", a[0], a[1]));
        return sb.toString();
}

    public Resultado regresionLinealMultiple(double[][] puntos) throws IllegalArgumentException {
        if (puntos == null || puntos.length < 3) {
            throw new IllegalArgumentException("Se requieren al menos 3 puntos para regresion lineal multiple");
        }

        int n = puntos.length;
        double sumX1 = 0, sumX2 = 0, sumY = 0;
        double sumX1X1 = 0, sumX2X2 = 0, sumX1X2 = 0;
        double sumX1Y = 0, sumX2Y = 0;

        for (double[] p : puntos) {
            double x1 = p[0], x2 = p[1], y = p[2];
            sumX1 += x1;
            sumX2 += x2;
            sumY += y;
            sumX1X1 += x1 * x1;
            sumX2X2 += x2 * x2;
            sumX1X2 += x1 * x2;
            sumX1Y += x1 * y;
            sumX2Y += x2 * y;
        }

        double[][] matriz = {
            {n, sumX1, sumX2, sumY},
            {sumX1, sumX1X1, sumX1X2, sumX1Y},
            {sumX2, sumX1X2, sumX2X2, sumX2Y}
        };

        SolucionEcuaciones solver = new SolucionEcuaciones();
        double[] a = solver.gaussJordan(matriz);

        StringBuilder sb = new StringBuilder();
        sb.append("REGRESION LINEAL MULTIPLE (y = a0 + a1x1 + a2x2)\n\n");
        sb.append("Numero de puntos (n) = ").append(n).append("\n\n");

        sb.append("Sumatorias:\n");
        sb.append(String.format("sum x1  = %.4f\n", sumX1));
        sb.append(String.format("sum x2  = %.4f\n", sumX2));
        sb.append(String.format("sum y   = %.4f\n", sumY));
        sb.append(String.format("sum x1^2= %.4f\n", sumX1X1));
        sb.append(String.format("sum x2^2= %.4f\n", sumX2X2));
        sb.append(String.format("sum x1x2= %.4f\n", sumX1X2));
        sb.append(String.format("sum x1y = %.4f\n", sumX1Y));
        sb.append(String.format("sum x2y = %.4f\n\n", sumX2Y));

        sb.append("Matriz ampliada (ecuaciones normales):\n");
        for (double[] fila : matriz) {
            sb.append(String.format("[ %.4f  %.4f  %.4f | %.4f ]\n", fila[0], fila[1], fila[2], fila[3]));
        }

        sb.append("\nResolviendo por Gauss-Jordan (resultado):\n");
        sb.append(String.format("a0 = %.4f\n", a[0]));
        sb.append(String.format("a1 = %.4f\n", a[1]));
        sb.append(String.format("a2 = %.4f\n\n", a[2]));

        sb.append("Ecuacion final:\n");
        sb.append(String.format("y = %.4f + %.4fx1 + %.4fx2\n", a[0], a[1], a[2]));

        return new Resultado(a, sb.toString());
    }

public String despliegaFuncionLineal(double[] a) {
    StringBuilder sb = new StringBuilder();
    sb.append("Funcion Lineal Multiple:\n\n");
    sb.append("y = ");
    for (int i = 0; i < a.length; i++) {
        if (i == 0) {
            sb.append(String.format("%.6f", a[i]));
        } else {
            sb.append(String.format(" + %.6f*x%d", a[i], i));
        }
    }
    return sb.toString();
}

}