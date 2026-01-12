/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package solid_l;

/**
 *
 * @author jepeh
 */
public class SOLID_l {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        ProductoFisico teclado = new ProductoFisico("Teclado", 50.0, 1.2);
        ProductoDijital ebook = new ProductoDijital("Libro PDF", 10.0);

        System.out.println("Envio Teclado: " + teclado.calcularCostoEnvio());
        
    }
    }
    

