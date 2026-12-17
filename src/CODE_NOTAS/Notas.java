/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package CODE_NOTAS;

import javax.swing.JOptionPane;

/**
 *
 * @author Victor Daniel
 */
public class Notas {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int n = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el número de estudiantes:"));
        double[] notas = new double[n];

       
        for (int i = 0; i < n; i++) {
            double nota;
            do {
                nota = Double.parseDouble(JOptionPane.showInputDialog("Ingrese la nota del estudiante " + (i + 1) + " (0 a 5):"));
            } while (nota < 0 || nota > 5);
            notas[i] = nota;
        }

        
        mostrarReporte(notas, "REPORTE");

        // Preguntar si desea aplicar bonificación
        int aplicarBonificacion = JOptionPane.showConfirmDialog(null, "¿Desea aplicar bonificación de +0.5 a notas mayores de 2?", "Bonificación", JOptionPane.YES_NO_OPTION);
        if (aplicarBonificacion == JOptionPane.YES_OPTION) {
            for (int i = 0; i < notas.length; i++) {
                if (notas[i] > 2) {
                    notas[i] += 0.5;
                    if (notas[i] > 5) {
                        notas[i] = 5;
                    }
                }
            }
            mostrarReporte(notas, "Reporte con bonificación aplicada");
        }
    }

    public static void mostrarReporte(double[] notas, String titulo) {
        double suma = 0;
        double mayor = notas[0], menor = notas[0];
        int aprobados = 0, reprobados = 0;

        for (double nota : notas) {
            suma += nota;
            if (nota > mayor) mayor = nota;
            if (nota < menor) menor = nota;
            if (nota >= 3) aprobados++;
            else reprobados++;
        }

        double promedio = suma / notas.length;

        String reporte = titulo + "\n" +
                         "\nPromedio del curso: " + String.format("%.2f", promedio) +
                         "\nNota más alta: " + mayor +
                         "\nNota más baja: " + menor +
                         "\nEstudiantes aprobados: " + aprobados +
                         "\nEstudiantes reprobados: " + reprobados;

        JOptionPane.showMessageDialog(null, reporte );
    }
    
        
        
        
        
       
    }
    

