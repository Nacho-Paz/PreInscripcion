/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;
import model.DataBase;
import model.PreInscripto;
import view.VistaPreliminar;

/**
 *
 * @author ignac
 */
public class PreliminarController {

    static VistaPreliminar ventana = new VistaPreliminar();

    public static void mostrar() {
        ventana.setVisible(true);

        DataBase db = new DataBase();
        ArrayList<PreInscripto> pres = db.obtenerPreInscriptos();
        DefaultTableModel model = (DefaultTableModel) ventana.getTableDatos().getModel();
        
        model.setNumRows(0);
        
        for (PreInscripto pre : pres) {
            Object[] fila = new Object[14];
            fila[0] = pre.getIdPI();
            fila[1] = pre.getNombre();
            fila[2] = pre.getApellido();
            fila[3] = pre.getDocumento();
            fila[4] = pre.getSexo();
            fila[5] = pre.getDomicilio();
            fila[6] = pre.getProvincia().getNombre();
            fila[7] = pre.getColegio().getNombre();
            fila[8] = pre.getColegio().getTitulo();
            fila[9] = pre.getColegio().getAnioEgreso();
            fila[10] = pre.getCarrera().getNombre();
            fila[11] = pre.getTurno();
            fila[12] = pre.getSede().getNombre();
            fila[13] = pre.getFecha().getDia() + "/" + pre.getFecha().getMes() + "/" + pre.getFecha().getAnio();
            
            model.addRow(fila);
        }
        
    }

    public static void ocultar() {ventana.setVisible(false);}

    public static void volver() {
        ocultar();
        PrincipalController.mostrar();
    }
}
