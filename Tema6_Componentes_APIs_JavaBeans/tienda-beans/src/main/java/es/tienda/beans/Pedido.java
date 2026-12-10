package es.tienda.beans;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.io.Serializable;

/**
 * Receptor de cambios de stock que avisa cuando baja del mínimo.
 *
 * @author dam216@iesmhp.local
 */
public class Pedido implements PropertyChangeListener, Serializable {

    @Override
    public void propertyChange(PropertyChangeEvent evt) {
        Producto producto = (Producto) evt.getSource();
        int stockNuevo = (int) evt.getNewValue();
        if (stockNuevo < producto.getStockMinimo()) {
            System.out.println("Stock de " + producto.getDescripcion()
                    + ": " + evt.getOldValue() + " -> " + stockNuevo);
            System.out.println("REALIZAR PEDIDO de " + producto.getDescripcion());
        }
    }
}
