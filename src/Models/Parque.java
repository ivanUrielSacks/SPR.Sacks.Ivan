
package Models;

import Exceptions.AtraccionDuplicadaException;
import java.util.ArrayList;


public class Parque 
{
    private ArrayList<Atraccion> atracciones = new ArrayList<>();
    
    public void agregar(Atraccion nueva) throws AtraccionDuplicadaException
    {
        for(Atraccion a : atracciones)
        {
            if(a.getIdAtraccion() == nueva.getIdAtraccion())
            {
                throw new AtraccionDuplicadaException("Ya existe una atraccion con el id"
                        + nueva.getIdAtraccion());
            }
        }
        atracciones.add(nueva);
    }
    
    public ArrayList <Atraccion> getAtracciones()
    {
        return atracciones;
    }
    
    public void setAtracciones(ArrayList<Atraccion> atracciones)
    {
        this.atracciones = atracciones;
    }
    
    public double calcularCostoTotal()
{
    double total = 0;
    for (Atraccion a : atracciones)
    {
        total += a.getCostoMantenimiento();
    }
    return total;
}
    
    public boolean eliminar(Atraccion atraccion)
    {
        if (atraccion == null) return false;
        return atracciones.remove(atraccion);
    }
}
