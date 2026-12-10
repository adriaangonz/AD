package es.tienda.beans;

import java.beans.PropertyVetoException;
import java.util.Arrays;

/**
 * Clase de prueba para los eventos y propiedades de Producto.
 *
 * @author dam216@iesmhp.local
 */
public class PruebaEventos {

    public static void main(String[] args) {
        Producto teclado = new Producto(1, "Teclado USB", 10, 3, 24.90);
        teclado.addPropertyChangeListener(new Pedido());
        teclado.addVetoableChangeListener(new ControlPrecio());

        // Apartados 1 y 2
        teclado.setStockActual(5);
        teclado.setStockActual(2);
        try {
            teclado.setPvp(21.50);
            teclado.setPvp(-4);
        } catch (PropertyVetoException e) {
            System.out.println("Cambio vetado: " + e.getMessage());
        }
        System.out.println(teclado);

        // Apartado 3
        System.out.println("Prueba subida > 20 %");
        try {
            teclado.setPvp(30.00);
        } catch (PropertyVetoException e) {
            System.out.println("Cambio vetado: " + e.getMessage());
        }
        System.out.println("PVP actual: " + teclado.getPvp() + " €");
        
    }
}
