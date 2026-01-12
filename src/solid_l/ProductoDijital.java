/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package solid_l;

/**
 *
 * @author jepeh
 */
public class ProductoDijital extends Producto {
    public ProductoDijital(String nombre, double precio) {
        super(nombre, precio);
    }

    @Override
    public double getPrecio() { return precio; }
}
