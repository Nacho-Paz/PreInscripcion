/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import javax.swing.table.DefaultTableModel;
import model.DataBase;
import model.PreInscripto;
import view.VistaListaCarrera;

/**
 *
 * @author ignac
 */
public class ListaCarreraController {

    static VistaListaCarrera ventana = new VistaListaCarrera();

    public static void mostrar() {
        ventana.setVisible(true);
        
        DataBase db = new DataBase();
        ArrayList<PreInscripto> pres = db.obtenerPreInscriptos();
        DefaultTableModel model = (DefaultTableModel) ventana.getTablaCarrera().getModel();
        
        model.setNumRows(0);
        
        Map<String, Integer> carrerasCantidad = new HashMap<>();
        
        for (PreInscripto pre : pres) {
            String nombreCarrera = pre.getCarrera().getNombre();
            //Guardo la cantidad por provincia
            carrerasCantidad.put(nombreCarrera, carrerasCantidad.getOrDefault(nombreCarrera, 0) + 1);
        }
        
        for (Map.Entry<String, Integer> entry : carrerasCantidad.entrySet()) {
            Object[] fila = new Object[2];
            fila[0] = entry.getKey();
            fila[1] = entry.getValue();
            
            model.addRow(fila);
        }
    }

    public static void ocultar() {ventana.setVisible(false);}

    public static void volver() {
        ocultar();
        PrincipalController.mostrar();
    }
}
