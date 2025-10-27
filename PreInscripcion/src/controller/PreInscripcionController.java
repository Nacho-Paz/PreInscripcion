/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import model.DataBase;
import model.Persona;
import model.PreInscripto;
import view.VistaPreInscripcion;

/**
 *
 * @author ignac
 */
public class PreInscripcionController {
    static VistaPreInscripcion ventana = new VistaPreInscripcion();
    
    public static void mostrar(){ventana.setVisible(true);}
    public static void ocultar(){ventana.setVisible(false);}
    public static PreInscripto pin;
    
    public static void volver(){
        ocultar();
        PrincipalController.mostrar();
    }
    
    public static void siguiente(){
        String nombre = ventana.getInputNombre().getText();
        String apellido = ventana.getInputApellido().getText();
        int documento = Integer.parseInt(ventana.getInputDocumento().getText());
        String sexo = (String) ventana.getBoxSexo().getSelectedItem();
        String domicilio = ventana.getInputDomicilio().getText();
        String provincia = (String) ventana.getBoxProvincia().getSelectedItem();
        
        Persona persona = new Persona(nombre, apellido, documento, sexo, domicilio);
        DataBase db = new DataBase();
        PreInscripto pre = db.agregarPersona(persona,provincia);
        pin = pre;
        
        ventana.getInputNombre().setText("");
        ventana.getInputApellido().setText("");
        ventana.getInputDocumento().setText("");
        ventana.getBoxSexo().setSelectedItem("");
        ventana.getInputDomicilio().setText("");
        ventana.getBoxProvincia().setSelectedItem("");
        
        ocultar();
        ColegioController.mostrar();
    }
}
