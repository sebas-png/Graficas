package graficas;

import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Image;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.JFreeChart;
import org.jfree.data.category.DefaultCategoryDataset;
import java.io.File;
import java.io.FileOutputStream;
import org.jfree.chart.ChartUtils;
import org.jfree.data.general.DefaultPieDataset;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author shdez
 */
public class clsChart {
    
    public void generarGraficaCircular(){
       // 1. Variables para el conteo (Paso 2 de tu actividad)
        int articulosEconomicos = 0;
        int articulosPremium = 0;
        
        Document documento = new Document();
        
        try {
            // Configuración del archivo de salida
            PdfWriter.getInstance(documento, new FileOutputStream("Dashboard_Categorias.pdf"));
            documento.open();
            
            // 2. Lectura del archivo stock_almacen.txt
            BufferedReader br = new BufferedReader(new FileReader("stock_almacen.txt"));
            String linea;
            
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split("\\|"); // Usando el separador pipe de tu imagen
                
                if (datos.length >= 2) {
                    String descripcion = datos[0];
                    // Parseamos el precio (suponiendo que está en la segunda posición)
                    double precio = Double.parseDouble(datos[1].trim());
                    
                    // Lógica de clasificación
                    if (precio <= 500.0) {
                        articulosEconomicos++;
                    } else {
                        articulosPremium++;
                    }
                    System.out.println(descripcion + " - $" + precio);
                }
            }
            br.close();

            // 3. Construir la Gráfica (Paso 3 de tu actividad)
            DefaultPieDataset dataset = new DefaultPieDataset(); 
            dataset.setValue("Económicos (<= $500)", articulosEconomicos); 
            dataset.setValue("Premium (> $500)", articulosPremium);

            JFreeChart graficaPastel = ChartFactory.createPieChart(
                    "Distribución por Rango de Precio", // Título
                    dataset, 
                    true, true, false
            );

            // 4. Guardar gráfica temporal y meterla al PDF
            File archivoGraficaTemp = new File("pie_chart_temp.png"); 
            ChartUtils.saveChartAsPNG(archivoGraficaTemp, graficaPastel, 500, 350); 

            // Insertar en el PDF
            Image img = Image.getInstance(archivoGraficaTemp.getAbsolutePath());
            img.setAlignment(Element.ALIGN_CENTER);
            
            documento.add(new Paragraph("REPORTE ESTRATÉGICO DE INVENTARIO\n\n"));
            documento.add(img); // Inyectamos la gráfica
            
            documento.close();
            System.out.println("Gráfica de pastel generada e inyectada con éxito.");
            
            // Borrar imagen temporal para mantener limpia la raíz
            archivoGraficaTemp.delete();

        } catch (Exception e) {
            System.out.println("Mensaje de error: " + e.getMessage());
    }
    }
    
}
