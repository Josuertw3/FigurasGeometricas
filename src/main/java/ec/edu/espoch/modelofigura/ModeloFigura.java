/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ec.edu.espoch.modelofigura;

/**
 *
 * @author AKRU
 */
public class ModeloFigura {

    public static void main(String[] args) {
        System.out.println( "Datos del cuadrado");
     
        Cuadrado cuadrado = new Cuadrado(2);
        float area = cuadrado.calcularArea();
         float perimetro= cuadrado.Perimetro();
        System.out.println("Area"+area);
        System.out.println("Perimetro"+perimetro);
        
        System.out.println("-------------------");
        
        System.out.println("Datos del Rectangulo");
        
        Rectangulo rectangulo = new Rectangulo(4.5f,5.3f);
        float alturaX =rectangulo.Perimetro();
        float areaX= rectangulo.calcularArea();
        System.out.println("Area"+areaX);
        System.out.println("Perimetro"+alturaX);
        System.out.println("---------------------");
        
        System.out.println("Datos del circulo");
        Circulo circulito = new Circulo(8);
        float areaC = circulito.calcularArea();
        float perimetroX = circulito.Perimetro();
        System.out.println("Area : " + areaC + "cm");
        System.out.println("Perimetro : " + perimetroX + "cm");
        System.out.println("------------------------");
        
        
        System.out.println("Datos de Triangulo");
        Triangulo triangulito = new Triangulo(8, 12);
        float areass = triangulito.calcularArea();
        float perisc = triangulito.Perimetro();
        float hipot = triangulito.Hipotenusa();
        String deterTriangulo = triangulito.TipoTriangulo();
        System.out.println("Area: " + areass + " en cm");
        System.out.println("Perimetro: " + perisc + "en cm");
        System.out.println("Hipotenusa: " + hipot + "en cm");
        System.out.println("El  tipo de triangulo es : " + deterTriangulo);
        System.out.println("------------------------");

        
    }

    
}
