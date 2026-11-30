/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.io.Serializable;
import java.util.List;

/**
 *
 * @author kevin
 */
public class Proyecto implements Serializable{
    private String nombre;
    private boolean finalizado;
    private List<Tarea> tareas;
    private static final long serialVersionUID = 8799656478674716638L;

    
    
    
    
    public Proyecto(String nombre,List<Tarea> tareas ){
        this.nombre=nombre;
        this.tareas=tareas;
    
    }

    public String getNombre() {
        return nombre;
    }

    public boolean isFinalizado() {
        return finalizado;
    }

    public List<Tarea> getTareas() {
        return tareas;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setFinalizado(boolean finalizado) {
        this.finalizado = finalizado;
    }

    public void setTareas(List<Tarea> tareas) {
        this.tareas = tareas;
    }
    
    
    
    
    
    public double calcularAvance(){
        double cf=0.0;
        double ct=0.0;
       //otra forma
//       int ct;
//       ct.this.tareas.size();
        for(Tarea t:this.tareas){
            ct+=1;
            if(t.getEstado()==TareaEstado.FINALIZADO){
                cf+=1;
            }
        }
        double total=cf/ct;
        
        
        return total;
    
    
    }
    
}
