/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tarea13;

/**
 *
 * @author SUPER USUARIO
 */
public class Tarea13 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        double base = 15.5;
        double altura = 10.0;

        double resultado = calcularAreaRectangulo(base, altura);

        System.out.println("--- Cálculo de Área ---");
        System.out.println("Base: " + base);
        System.out.println("Altura: " + altura);
        System.out.println("El área total es: " + resultado);
    }

    /**
     * Método que calcula el área de un rectángulo
     * @param b Base del rectángulo
     * @param h Altura del rectángulo
     * @return El producto de la base por la altura
     */
    public static double calcularAreaRectangulo(double b, double h) {
        double area = b * h;
       
        return area;
    }
    
}
