/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import Modelo.archivos.EscritorEstadistica;
import Modelo.archivos.LectorEstadistica;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayList;

/**
 *
 * @author 50684
 */
public class RegistroEstadisticas {
    
    private String csv_location;
    private ArrayList <Estadisticas> estadisticas;
    private EscritorEstadistica escritorEstadistica;
    private LectorEstadistica lectorEstadistica;

    public RegistroEstadisticas(String csv_location) {
        this.csv_location = csv_location;
        estadisticas = new ArrayList<>();
        escritorEstadistica = new EscritorEstadistica(csv_location);
        lectorEstadistica = new LectorEstadistica(csv_location);
    }
    
    public String agregarEstadistica(Estadisticas estadistica) {
        if (estadistica != null) {
            estadisticas.add(estadistica);
            escritorEstadistica.escribir(estadisticas);
            return "Estadistica agregada";
        } else {
            return "Error al agregar la estadistica";
        }
    }
    
     public int buscarCliente(String id) {
        estadisticas = new ArrayList<>();
        //estadisticas.addAll(lectorEstadistica.leer());

        if (!id.isBlank()) {
            for (int i = 0; i < estadisticas.size(); i++) {
                if (estadisticas.get(i) != null) {
                    if (estadisticas.get(i).getNombre().equals(id)) {
                        return i;
                    }

                }
            }
        }
        return -1;
    }
    
    
    public String[][] getDatosMatriz() {

        estadisticas = new ArrayList<>();
        estadisticas.addAll(lectorEstadistica.leer());

        String[][] datosMatriz = new String[estadisticas.size()][Estadisticas.tbl_etiquetas.length];

        for (int i = 0; i < estadisticas.size(); i++) {
            datosMatriz[i][0] = estadisticas.get(i).getNombre();
            datosMatriz[i][1] = estadisticas.get(i).getPuntos();

        }
        return datosMatriz;

    }
    
    
    
    
}
