/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package ec.edu.espol.deberfx;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.VBox;
import modelo.Plataforma;
import modelo.Proyecto;
import modelo.ProyectoGrupal;

/**
 * FXML Controller class
 *
 * @author kevin
 */
public class CalculadoraEspolController implements Initializable {

    @FXML
    private TextField texto;
    @FXML
    private FlowPane panel;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void buscar(ActionEvent event) {
        
        
        
        
        
        try{
            
            Plataforma.serializar();
            
            
            
            
            VBox vb;
            Label lb1,lb2,lb3,lb4;
            int porcentaje=Integer.parseInt(texto.getText());
            
            if(texto.getText()!=null){
            Plataforma.cargarProyectos();
            
            for (Proyecto proyectos:Plataforma.proyectos){
                if(proyectos instanceof ProyectoGrupal){
                    ProyectoGrupal pg=(ProyectoGrupal)proyectos;
                    if(proyectos.calcularAvance()<porcentaje){
                        vb=new VBox();
                        lb1=new Label(pg.getNombre());
                        lb1.setStyle("-fx-font-weight: bold");
                        lb2=new Label("Avance: "+proyectos.calcularAvance()+" %");
                        lb3=new Label("Tipo: Grupal");
                        lb4=new Label("Integrantes: "+((ProyectoGrupal) proyectos).obtenerIntegrantes());
                        vb.getChildren().addAll(lb1,lb2,lb3,lb4);
                        panel.getChildren().add(vb);
                    }
                   
                }
                else{
                    if(proyectos.calcularAvance()<porcentaje){
                        vb=new VBox();
                        lb1=new Label(proyectos.getNombre());
                        lb1.setStyle("-fx-font-weight: bold");
                        lb2=new Label("Avance: "+proyectos.calcularAvance()+" %");
                        lb3=new Label("Tipo: Individual");
                        vb.getChildren().addAll(lb1,lb2,lb3);
                        panel.getChildren().add(vb);

                    }
                }
            }
            }
        }
        catch(Exception e){
            Alert a= new Alert(Alert.AlertType.INFORMATION,"El valor debe estar entre 0 y 100");
            a.show();
         
    }
        
        }    

    @FXML
    private void clear(ActionEvent event) {
        
        panel.getChildren().clear();
        
        
    }
    }
    

