/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.modelofigura;

/**
 *
 * @author AKRU
 */
public class Circulo {
    public float radio;

    public Circulo(float radio) {
        this.radio = radio;
    }
     
    public float calcularArea(){
        
        
        
        
       return 3.14f*(radio*radio) ; 
    }
    
    public float Perimetro(){
    
     return 2*(3.14f*radio);
    }
}

