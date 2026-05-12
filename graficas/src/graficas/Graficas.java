/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package graficas;

/**
 *
 * @author shdez
 */
public class Graficas {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        clsChart cGrafica = new clsChart();
        cGrafica.generarGraficaCircular();
        clsPDF cPDF = new clsPDF();
        cPDF.generarPDF();
    }

}
