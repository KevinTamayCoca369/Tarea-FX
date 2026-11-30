/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.io.Serializable;

/**
 *
 * @author kevin
 */
public class Tarea implements Serializable{
    private String nombre;
    private TareaEstado estado;
    
    public Tarea(String nombre){
    this.nombre=nombre;
    }

    public Tarea(String nombre, TareaEstado estado) {
        this.nombre = nombre;
        this.estado = estado;
    }
    
    public String getNombre() {
        return nombre;
    }

    public TareaEstado getEstado() {
        return estado;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEstado(TareaEstado estado) {
        this.estado = estado;
    }
    
    
}
