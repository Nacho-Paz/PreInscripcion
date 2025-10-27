/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.ArrayList;

/**
 *
 * @author ignac
 */
public class PreInscripcion {
    private int idPreinscripcion;
    private ArrayList<PreInscripto> preInscriptos;

    public PreInscripcion() {
    }

    public PreInscripcion(ArrayList<PreInscripto> preInscriptos) {
        this.preInscriptos = preInscriptos;
    }

    public PreInscripcion(int idPreinscripcion, ArrayList<PreInscripto> preInscriptos) {
        this.idPreinscripcion = idPreinscripcion;
        this.preInscriptos = preInscriptos;
    }

    public ArrayList<PreInscripto> getPreInscriptos() {
        return preInscriptos;
    }

    public void setPreInscriptos(ArrayList<PreInscripto> preInscriptos) {
        this.preInscriptos = preInscriptos;
    }

    public int getIdPreinscripcion() {
        return idPreinscripcion;
    }

    public void setIdPreinscripcion(int idPreinscripcion) {
        this.idPreinscripcion = idPreinscripcion;
    }
    
    public void agregarPre(PreInscripto pre){
        preInscriptos.add(pre);
    }

    @Override
    public String toString() {
        return "PreInscripcion{" + "preInscriptos=" + preInscriptos + '}';
    }
    
    
}
