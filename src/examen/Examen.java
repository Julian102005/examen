/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package examen;
import java.util.Scanner;
/**
 *
 * @author julianmunoz
 */
public class Examen {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        try ( // TODO code application logic here
        // METODO PRINCIPAL
                Scanner teclado = new Scanner(System.in)) {
            double valorCompra;
            int cantidadProductos;
            double descuento;
            double valorFinal;
            String tipoCompra;
            
            // Solicitar datos
            System.out.println("Ingrese el valor de la compra:");
            valorCompra = teclado.nextDouble();
            
            System.out.println("Ingrese la cantidad de productos:");
            cantidadProductos = teclado.nextInt();
            
            // Validar datos
            if (validarDatos(valorCompra, cantidadProductos)) {
                
                // Calcular descuento
                descuento = calcularDescuento(valorCompra);
                
                // Calcular valor final
                valorFinal = valorCompra - descuento;
                
                // Determinar tipo de compra
                tipoCompra = clasificarcompra(valorCompra);
                
                // Mostrar resultados
                System.out.println("Valor de la compra: $" + valorCompra);
                System.out.println("Cantidad de productos: " + cantidadProductos);
                System.out.println("Descuento: $" + descuento);
                System.out.println("Valor final a pagar: $" + valorFinal);
                System.out.println("Tipo de compra: " + tipoCompra);
                
            } else {
                System.out.println("Error: los valores deben ser mayores que 0");
            }
        }
    }

    // METODO 1: VALIDAR DATOS
    public static boolean validarDatos(double valor, int cantidad) {

        return valor > 0 && cantidad > 0;
    }

    // METODO 2: CALCULAR DESCUENTO
    public static double calcularDescuento(double valor) {

        if (valor >= 100000) {
            return valor * 0.10;
        } else {
            return 0;
        }
    }

    // METODO 3: DETERMINAR TIPO DE COMPRA
    public static String clasificarcompra(double valor) {

        if (valor >= 5) {
            return "Compra grande";
        } else {
            return "Compra pequeña";
        }
    }
}

   
        
    
    
   
      


 

   

    
        
 
    
  
  
        
  

