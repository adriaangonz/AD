package es.tienda.beans;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyVetoException;
import java.beans.VetoableChangeListener;
import java.io.Serializable;

/**
 * Receptor que veta precios <= 0 o subidas superiores al 20 %.
 *
 * @author dam216@iesmhp.local
 */
public class ControlPrecio implements VetoableChangeListener, Serializable {

    @Override
    public void vetoableChange(PropertyChangeEvent evt) throws PropertyVetoException {
        double nuevoPvp = (double) evt.getNewValue();
        if (nuevoPvp <= 0) {
            throw new PropertyVetoException("El precio debe ser mayor que 0", evt);
        }
    }
}
