/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import model.Carrera;
import model.DataBase;
import model.Fecha;
import model.PreInscripto;
import model.Sede;
import view.VistaDeInscripcion;

/**
 *
 * @author ignac
 */
public class DeInscripcionController {

    static VistaDeInscripcion ventana = new VistaDeInscripcion();
    public static PreInscripto pin = ColegioController.pin;

    public static void mostrar() {
        ventana.setVisible(true);
    }

    public static void ocultar() {
        ventana.setVisible(false);
    }

    public static void agregarAlumno() {
        String carrera = (String) ventana.getBoxCarrera().getSelectedItem();
        String turno = (String) ventana.getBoxTurno().getSelectedItem();
        String sede = (String) ventana.getBoxSede().getSelectedItem();

        DataBase db = new DataBase();
        System.out.println(carrera);
        Carrera car = db.encontrarCarrera(carrera);
        System.out.println(sede);
        Sede sed = db.encontrarSede(sede);
        Fecha fec = db.agregarFecha(new Fecha());
        
        
        pin.setFecha(fec);
        pin.setCarrera(car);
        System.out.println("Carrera set");
        pin.setTurno(turno);
        System.out.println("Turno set");
        pin.setSede(sed);
        System.out.println("Sed set");
        db.agregarPre(pin);
        
        ventana.getBoxCarrera().setSelectedItem("");
        ventana.getBoxTurno().setSelectedItem("");
        ventana.getBoxSede().setSelectedItem("");

        ocultar();
        PrincipalController.mostrar();
    }

}
