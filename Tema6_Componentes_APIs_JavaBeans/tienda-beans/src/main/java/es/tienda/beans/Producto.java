package es.tienda.beans;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.beans.PropertyVetoException;
import java.beans.VetoableChangeListener;
import java.beans.VetoableChangeSupport;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * JavaBean Producto con propiedades simples, ligada (stockActual),
 * restringida (pvp) e indexada (etiquetas).
 *
 * @author dam216@iesmhp.local
 */
public class Producto implements Serializable {

    private int idProducto;
    private String descripcion;
    private int stockActual;
    private int stockMinimo;
    private BigDecimal pvp;
    private String[] etiquetas;

    private final PropertyChangeSupport soporteCambios = new PropertyChangeSupport(this);
    private final VetoableChangeSupport soporteVeto = new VetoableChangeSupport(this);

    public Producto() {
    }

    public Producto(int idProducto, String descripcion, int stockActual, int stockMinimo, BigDecimal pvp) {
        this.idProducto = idProducto;
        this.descripcion = descripcion;
        this.stockActual = stockActual;
        this.stockMinimo = stockMinimo;
        this.pvp = pvp;
    }

    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getStockActual() {
        return stockActual;
    }

    public void setStockActual(int nuevoStock) {
        int stockAnterior = this.stockActual;
        this.stockActual = nuevoStock;
        soporteCambios.firePropertyChange("stockActual", stockAnterior, nuevoStock);
    }

    public void addPropertyChangeListener(PropertyChangeListener receptor) {
        soporteCambios.addPropertyChangeListener(receptor);
    }

    public void removePropertyChangeListener(PropertyChangeListener receptor) {
        soporteCambios.removePropertyChangeListener(receptor);
    }

    public int getStockMinimo() {
        return stockMinimo;
    }

    public void setStockMinimo(int stockMinimo) {
        this.stockMinimo = stockMinimo;
    }

    public BigDecimal getPvp() {
        return pvp;
    }

    public void setPvp(BigDecimal nuevoPvp) throws PropertyVetoException {
        BigDecimal pvpAnterior = this.pvp;
        soporteVeto.fireVetoableChange("pvp", pvpAnterior, nuevoPvp);
        this.pvp = nuevoPvp;
    }

    public void addVetoableChangeListener(VetoableChangeListener receptor) {
        soporteVeto.addVetoableChangeListener(receptor);
    }

    public void removeVetoableChangeListener(VetoableChangeListener receptor) {
        soporteVeto.removeVetoableChangeListener(receptor);
    }

    public String[] getEtiquetas() {
        return etiquetas;
    }

    public String getEtiquetas(int index) {
        return etiquetas[index];
    }

    public void setEtiquetas(String[] etiquetas) {
        this.etiquetas = etiquetas;
    }

    public void setEtiquetas(int index, String etiqueta) {
        this.etiquetas[index] = etiqueta;
    }

    @Override
    public String toString() {
        return idProducto + " - " + descripcion + " | stock " + stockActual
                + " (mín. " + stockMinimo + ") | " + pvp + " €";
    }
}
