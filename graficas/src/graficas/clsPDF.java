/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package graficas;

import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Image;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import java.io.BufferedReader;
import java.io.FileOutputStream;
import java.io.FileReader;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartUtils;
import org.jfree.chart.JFreeChart;
import org.jfree.data.general.DefaultPieDataset;

/**
 *
 * @author shdez
 */
public class clsPDF {
   
  public void GenerarPDF(){
       // 1. Configuración de fuentes usando iText
        Font fuenteTitulo = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16);
        Font fuenteSubtitulo = FontFactory.getFont(FontFactory.HELVETICA, 12);

        Document documento = new Document();

        try {
            PdfWriter.getInstance(documento, new FileOutputStream("Reporte_Inventario.pdf"));
            documento.open();
            
            // Aquí llamarías a la lógica de las gráficas
            
            documento.close();
            System.out.println("PDF generado con éxito!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
     
      }
    }

    void generarPDF() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
