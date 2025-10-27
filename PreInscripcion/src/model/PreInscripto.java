/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;


/**
 *
 * @author ignac
 */
public class PreInscripto extends Persona {

    private int idPI;
    private Colegio colegio;
    private Fecha fecha;
    private Carrera carrera;
    private String turno;
    private Sede sede;
    private int preinscripcionId;

    public PreInscripto() {
    }

    public PreInscripto(Colegio colegio, Carrera carrera, String turno, Sede sede) {
        this.colegio = colegio;
        this.carrera = carrera;
        this.turno = turno;
        this.sede = sede;
    }

    public PreInscripto(Colegio colegio, Carrera carrera, String turno, Sede sede, String nombre, String apellido, int documento, String sexo, String domicilio) {
        super(nombre, apellido, documento, sexo, domicilio);
        this.colegio = colegio;
        this.carrera = carrera;
        this.turno = turno;
        this.sede = sede;
    }

    public int getIdPI() {
        return idPI;
    }

    public void setIdPI(int idPI) {
        this.idPI = idPI;
    }

    public Colegio getColegio() {
        return colegio;
    }

    public void setColegio(Colegio colegio) {
        this.colegio = colegio;
    }

    public Fecha getFecha() {
        return fecha;
    }

    public void setFecha(Fecha fecha) {
        this.fecha = fecha;
    }
    
    public String getTurno() {
        return turno;
    }

    public void setTurno(String turno) {
        this.turno = turno;
    }

    public Sede getSede() {
        return sede;
    }

    public void setSede(Sede sede) {
        this.sede = sede;
    }

    public int getPreinscripcionId() {
        return preinscripcionId;
    }

    public void setPreinscripcionId(int preinscripcionId) {
        this.preinscripcionId = preinscripcionId;
    }

    public Carrera getCarrera() {
        return carrera;
    }

    public void setCarrera(Carrera carrera) {
        this.carrera = carrera;
    }

    @Override
    public String toString() {
        return "PreInscripto{" + "idPI=" + idPI + ", colegio=" + colegio + ", fecha=" + fecha + ", carrera=" + carrera + ", turno=" + turno + ", sede=" + sede + ", preinscripcionId=" + preinscripcionId + '}';
    }
    
}
