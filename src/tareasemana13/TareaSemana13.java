/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tareasemana13;
import java.util.Scanner;

/**
 *
 * @author Dayvis
 */
public class TareaSemana13 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Calculadora de Precio Insumos");
        
        System.out.print("Ingresa el precio por unidad de 100 Lb de maiz: $");
        double precioUnidad = sc.nextDouble();
        System.out.print("Ingresa la cantidad exacta que necesita: ");
        int cantidadComprada = sc.nextInt();
        double precioTotal = calcularPrecio(precioUnidad, cantidadComprada);
        System.out.println(" ");
        System.out.println("El costo total a pagar es: $" + precioTotal);

        sc.close();
    }
    public static double calcularPrecio(double precio, int cantidad) {
        return precio * cantidad;
}
}