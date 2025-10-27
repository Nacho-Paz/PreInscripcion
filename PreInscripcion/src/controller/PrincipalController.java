/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import view.VistaPrincipal;

/**
 *
 * @author ignac
 */
public class PrincipalController {
    
    static VistaPrincipal ventana =  new VistaPrincipal();
    
    public static void mostrar(){ventana.setVisible(true);}
    public static void ocultar(){ventana.setVisible(false);}
    
    public static void mostrarPreliminar(){
        ocultar();
        PreliminarController.mostrar();
    }
    
    public static void mostrarListaOrigen(){
        ocultar();
        ListaOrigenController.mostrar();
    }
    
    public static void mostrarListaCarrera(){
        ocultar();
        ListaCarreraController.mostrar();
    }
    
    public static void mostrarPreinscripcion(){
        ocultar();
        PreInscripcionController.mostrar();
    }
    
    
}
