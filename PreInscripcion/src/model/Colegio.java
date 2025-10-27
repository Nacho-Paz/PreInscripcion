/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author ignac
 */
public class Colegio {
    private int idColegio;
    private String nombre;
    private String titulo;
    private int anioEgreso;

    public Colegio() {
    }

    public Colegio(String nombre, String titulo, int anioEgreso) {
        this.nombre = nombre;
        this.titulo = titulo;
        this.anioEgreso = anioEgreso;
    }

    public Colegio(int idColegio, String nombre, String titulo, int anioEgreso) {
        this.idColegio = idColegio;
        this.nombre = nombre;
        this.titulo = titulo;
        this.anioEgreso = anioEgreso;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getAnioEgreso() {
        return anioEgreso;
    }

    public void setAnioEgreso(int anioEgreso) {
        this.anioEgreso = anioEgreso;
    }

    public int getIdColegio() {
        return idColegio;
    }

    public void setIdColegio(int idColegio) {
        this.idColegio = idColegio;
    }

    @Override
    public String toString() {
        return "Colegio{" + "nombre=" + nombre + ", titulo=" + titulo + ", anioEgreso=" + anioEgreso + '}';
    }
    
    
}
