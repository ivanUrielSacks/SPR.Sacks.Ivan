
package Models;


public class AtraccionAcuatica extends Atraccion
{
    private double profundidadMaxima;

    public AtraccionAcuatica( int idAtraccion, String nombre, int capacidadMaxima, double costoMantenimiento, int anioInstalacion, Fabricante fabricante, 
            double profundidadMaxima) {
        super(idAtraccion, nombre, capacidadMaxima, costoMantenimiento, anioInstalacion, fabricante);
        this.profundidadMaxima = profundidadMaxima;
    }

    public double getProfundidadMaxima() {
        return profundidadMaxima;
    }

    public void setProfundidadMaxima(double profundidadMaxima) {
        this.profundidadMaxima = profundidadMaxima;
    }

    @Override
    public String toString() 
    {
        return super.toString() + " | Acuatica | " + profundidadMaxima + " M";
    }
    
    
}
