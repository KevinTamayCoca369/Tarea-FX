/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.io.Serializable;
import java.util.Objects;

/**
 *
 * @author kevin
 */
public class Integrante implements Serializable{
    private String nombre;
    private double porcentajeAvance;

    public Integrante(String nombre, double porcentajeAvance) {
        this.nombre = nombre;
        this.porcentajeAvance = porcentajeAvance;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPorcentajeAvance() {
        return porcentajeAvance;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPorcentajeAvance(double porcentajeAvance) {
        this.porcentajeAvance = porcentajeAvance;
    }


    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (this.getClass() != obj.getClass()) {
            return false;
        }
        Integrante other = (Integrante) obj;
        
        return other.getNombre().equals(this.getNombre());
    }
    
    
    
    
}
