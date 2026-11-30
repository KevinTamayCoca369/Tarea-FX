/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author kevin
 */
public class Plataforma {
    public static List<Proyecto> proyectos;
    
    public static void cargarProyectos(){
        try(ObjectInputStream ops= new ObjectInputStream(new FileInputStream("Proyectos.dat"))){
        
            Plataforma.proyectos = (ArrayList<Proyecto>) ops.readObject();
        
        }catch(IOException io){
            System.out.println(io.getMessage());;
        
        }catch(ClassNotFoundException e){
            System.out.println(e.getMessage());
        }
    
    
    }
    public static void serializar(){
    try{
    File file = new File("proyectos.dat");
        FileOutputStream fos = new FileOutputStream(file);
        ObjectOutputStream oos = new ObjectOutputStream(fos);
        //haciendo proyecto
        Tarea t1 = new Tarea("T1",TareaEstado.FINALIZADO);
        Tarea t2 = new Tarea("T2",TareaEstado.FINALIZADO);
        Tarea t3 = new Tarea("T3",TareaEstado.FINALIZADO);
        ArrayList<Tarea> tareas = new ArrayList<>();
        tareas.add(t1);
        tareas.add(t2);
        tareas.add(t3);
        Integrante i1 = new Integrante("Jorge",50.0);
        Integrante i2 = new Integrante("Daniela",50.0);
        Integrante i3 = new Integrante("Anthony",40.0);
        Integrante i4 = new Integrante("Alexander",40.0);
        ArrayList<Integrante> integrantes = new ArrayList<>();
        integrantes.add(i1);
        integrantes.add(i2);
        integrantes.add(i3);
        integrantes.add(i4);
        Proyecto p1 = new Proyecto("POO",tareas);
        Proyecto p2 = new ProyectoGrupal("PPL 2",tareas,integrantes);
        Proyecto p3 = new Proyecto("ESTADISTICA",tareas);
        Proyecto p4 = new ProyectoGrupal("CALCULO VECTORIAL",tareas,integrantes);
        ArrayList<Proyecto> proyectoss = new ArrayList<>();
        proyectoss.add(p1);
        proyectoss.add(p2);
        proyectoss.add(p3);
        proyectoss.add(p4);
        oos.writeObject(proyectoss);
        oos.close();}catch(FileNotFoundException fd){
            System.out.println(fd.getMessage());
        
        }catch(IOException io){
        
        System.out.println(io.getMessage());
        }
    
    
    }
}
