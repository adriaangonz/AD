package es.tienda.beans;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.io.Serializable;

/**
 * Receptor de cambios de stock que avisa cuando el stock llega a 0.
 *
 * @author dam216@iesmhp.local
 */
public class AvisoAlmacen implements PropertyChangeListener, Serializable {

    @Override
    public void propertyChange(PropertyChangeEvent evt) {
        int stockNuevo = (int) evt.getNewValue();
        if (stockNuevo == 0) {
            System.out.println("Stock agotado");
        }
    }
}
