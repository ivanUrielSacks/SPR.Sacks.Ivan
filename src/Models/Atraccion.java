
package Models;

import java.io.Serializable;


public class Atraccion implements Serializable
{
    private static final long serialVersionUID = 1L;
    
    private int idAtraccion;
    private String nombre;
    private int capacidadMaxima;
    private double costoMantenimiento;
    private int anioInstalacion;
    private Fabricante fabricante;

    public Atraccion(int idAtraccion, String nombre, int capacidadMaxima, double costoMantenimiento, int anioInstalacion, Fabricante fabricante) {
        this.idAtraccion = idAtraccion;
        this.nombre = nombre;
        this.capacidadMaxima = capacidadMaxima;
        this.costoMantenimiento = costoMantenimiento;
        this.anioInstalacion = anioInstalacion;
        this.fabricante = fabricante;
    }

    public int getIdAtraccion() {
        return idAtraccion;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCapacidadMaxima() {
        return capacidadMaxima;
    }

    public double getCostoMantenimiento() {
        return costoMantenimiento;
    }

    public int getAnioInstalacion() {
        return anioInstalacion;
    }

    public Fabricante getFabricante() {
        return fabricante;
    }

    public void setIdAtraccion(int idAtraccion) {
        this.idAtraccion = idAtraccion;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCapacidadMaxima(int capacidadMaxima) {
        this.capacidadMaxima = capacidadMaxima;
    }

    public void setCostoMantenimiento(double costoMantenimiento) {
        this.costoMantenimiento = costoMantenimiento;
    }

    public void setAnioInstalacion(int anioInstalacion) {
        this.anioInstalacion = anioInstalacion;
    }

    public void setFabricante(Fabricante fabricante) {
        this.fabricante = fabricante;
    }

    @Override
    public String toString() 
    {
        return idAtraccion + " | " + nombre + " | " + "| Capacidad: " + capacidadMaxima
                + " | Mant.: $" + costoMantenimiento + " | Anio: " + anioInstalacion
                + " | Fabricante: " + fabricante.getRazonSocial();
    }
    
    @Override
    public boolean equals(Object o)
    {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Atraccion otra = (Atraccion) o;
        return idAtraccion == otra.idAtraccion;
    }

    @Override
    public int hashCode()
    {
        return Integer.hashCode(idAtraccion);
    }

    
}
