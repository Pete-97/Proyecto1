/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo.archivos;

import Modelo.Estadisticas;
import com.opencsv.CSVWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author 50684
 */
public class EscritorEstadistica {
    
    private String csv_location;//Ubicacion del archivo, aca pondremos solo el nombre pues el archivo esta en nuestro proyecto

    public EscritorEstadistica(String csv_location) {
        this.csv_location = csv_location;
    }

    public void escribir(ArrayList<Estadisticas> estadisticas) {
        CSVWriter salida;
        try {
            salida = new CSVWriter(new FileWriter(csv_location, false));
            salida.writeAll(procesarEstadistica(estadisticas));
            salida.close();

        } catch (IOException ex) {
            Logger.getLogger(Estadisticas.class.getName()).log(Level.SEVERE, null, ex);
        }

    }

    private List procesarEstadistica(ArrayList<Estadisticas> estadisticas) {
        List<String[]> lineas = new ArrayList<>();
        for (Estadisticas estadistica : estadisticas) {
            lineas.add(new String[]{estadistica.getNombre(), estadistica.getPuntos()});
        }

        return lineas;
    }//procesar cliente
    
}
