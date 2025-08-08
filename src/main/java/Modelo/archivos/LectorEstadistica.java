/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo.archivos;

import Modelo.Estadisticas;
import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author 50684
 */
public class LectorEstadistica {
    
    private String csv_location;

    public LectorEstadistica(String csv_location) {
        this.csv_location = csv_location;
    }

    public ArrayList<Estadisticas> leer() {
        List<String[]> lineas = null;
        ArrayList<Estadisticas> estadisticas = new ArrayList<>();
        Estadisticas estadistica;
        CSVReader entrada=null;
        
        try {
            entrada = new CSVReader(new FileReader(csv_location));
        } catch (FileNotFoundException ex) {
            Logger.getLogger(LectorEstadistica.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        try {
            lineas = entrada.readAll();
        } catch (IOException ex) {
            Logger.getLogger(LectorEstadistica.class.getName()).log(Level.SEVERE, null, ex);
        } catch (CsvException ex) {
            Logger.getLogger(LectorEstadistica.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        for (String[] linea : lineas) {
            estadistica = new Estadisticas(linea[0], linea[1]);
            estadisticas.add(estadistica);
        }
        
        return estadisticas;
    }
    
}
