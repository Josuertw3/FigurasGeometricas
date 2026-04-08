/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.modelofigura;

/**
 *
 * @author AKRU
 */
public class Rectangulo {
    public float base;
    public float altura;

    public Rectangulo(float base, float altura) {
        this.base = base;
        this.altura = altura;
    }
    
    public float calcularArea(){
        
        
        
       return base*altura; 
    }
    
    public float Perimetro(){
    
     return 2*(base+altura);
    }
}
