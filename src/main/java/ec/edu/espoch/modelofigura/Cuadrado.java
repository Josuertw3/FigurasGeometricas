/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.modelofigura;

/**
 *
 * @author AKRU
 */
public class Cuadrado {
    public float longitud;
    
    

    public Cuadrado(float longitud) {
        this.longitud = longitud;
    }
 
    public float calcularArea(){
        
        
        
       return longitud * longitud; 
    }
    
    public float Perimetro(){
    
     return 4*longitud;
    }
    
}

