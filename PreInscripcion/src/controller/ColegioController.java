/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import model.Colegio;
import model.DataBase;
import model.PreInscripto;
import view.VistaColegio;

/**
 *
 * @author ignac
 */
public class ColegioController {
    
    static VistaColegio ventana = new VistaColegio();
    
    public static void mostrar(){ventana.setVisible(true);}
    public static void ocultar(){ventana.setVisible(false);}
    public static PreInscripto pin = PreInscripcionController.pin;
    
    public static void siguiente(){
        String nombre = ventana.getInputNombre().getText();
        String titulo = ventana.getInputTitulo().getText();
        int egreso =(int) Integer.parseInt(ventana.getInputAnio().getText());
        
        Colegio cole = new Colegio(nombre, titulo, egreso);
        DataBase db = new DataBase();
        Colegio coleg = db.agregarColegio(cole);
        pin.setColegio(coleg);
        
        ventana.getInputNombre().setText("");
        ventana.getInputTitulo().setText("");
        ventana.getInputAnio().setText("");
        
        ocultar();
        DeInscripcionController.mostrar();
    }
    
}
