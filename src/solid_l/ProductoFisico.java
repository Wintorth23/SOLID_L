/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package solid_l;

/**
 *
 * @author jepeh
 */
public class ProductoFisico extends Producto implements Enviar {
    private double pesoKg;

    public ProductoFisico(String nombre, double precio, double pesoKg) {
        super(nombre, precio);
        this.pesoKg = pesoKg;
    }

    @Override
    public double getPrecio() { return precio; }

    @Override
    public double calcularCostoEnvio() {
        return pesoKg * 5.0;
    }
}

