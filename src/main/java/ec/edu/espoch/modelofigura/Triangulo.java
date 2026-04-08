/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.modelofigura;
import java.lang.Math;
/**
 *
 * @author AKRU
 */
public class Triangulo {
     public float base;
    public float altura;

    public Triangulo(float base, float altura) {
        this.base = base;
        this.altura = altura;
        
    }
    
    public float Hipotenusa(){
        
 
    
     return (float) Math.sqrt((base*base)+(altura*altura));
    }
    
    public float calcularArea(){
        
        
        
       return (base*altura)/2; 
    }
    
    public float Perimetro(){
    
     return base + altura + Hipotenusa();
    }
    
    public String TipoTriangulo(){
    float H = Hipotenusa();
        if (base == altura && base == H) {
            return "Equilatero";
        } else if (base == altura || base == H || altura == H) {
            return "Isosqueles";
        } else {
            return "Escaleno";
        }

    }
}
