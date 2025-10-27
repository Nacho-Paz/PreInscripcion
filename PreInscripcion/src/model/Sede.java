/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author ignac
 */
public class Sede {
    private int idSede;
    private String nombre;
    private String domicilio;

    public Sede() {
    }

    public Sede(int idSede, String nombre, String domicilio) {
        this.idSede = idSede;
        this.nombre = nombre;
        this.domicilio = domicilio;
    }

    public int getIdSede() {
        return idSede;
    }

    public void setIdSede(int idSede) {
        this.idSede = idSede;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDomicilio() {
        return domicilio;
    }

    public void setDomicilio(String domicilio) {
        this.domicilio = domicilio;
    }

    @Override
    public String toString() {
        return "Sede{" + "idSede=" + idSede + ", nombre=" + nombre + ", domicilio=" + domicilio + '}';
    }
    
    
}
