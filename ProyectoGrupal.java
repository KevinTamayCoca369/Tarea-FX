/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.List;

/**
 *
 * @author kevin
 */
public class ProyectoGrupal extends Proyecto{
    private List<Integrante> integrantes;

  public ProyectoGrupal(String nombre, List<Tarea> tareas, List<Integrante> integrantes ){
  super(nombre,tareas);
  this.integrantes=integrantes;
  }

    @Override
    public double calcularAvance() {
        
        double pAvance=0.0;
        for(Integrante inte:integrantes){
            pAvance+=inte.getPorcentajeAvance();
    
    }
      return pAvance/this.integrantes.size();
        
    }
    
    public boolean agregarIntegrante(Integrante i){
        if(!(integrantes.contains(i))){
            this.integrantes.add(i);
            return true;
        }
        return false;
    
    
    }
  public String obtenerIntegrantes(){
     String nombres = ""; 
  for(int i=0;i<integrantes.size();i++){
      if(i<integrantes.size()-1){
        nombres+=integrantes.get(i).getNombre()+"-";
      
      }
      else{
         nombres+=integrantes.get(i).getNombre();
      }
  
  }
  
  return nombres;
  
  
  }
    
 
    
    
    
}
