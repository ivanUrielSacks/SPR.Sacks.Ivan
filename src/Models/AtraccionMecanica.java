
package Models;


public class AtraccionMecanica extends Atraccion
{
    private double velocidadMaxima;

    public AtraccionMecanica(int idAtraccion, String nombre, int capacidadMaxima, double costoMantenimiento, int anioInstalacion, Fabricante fabricante, 
            double velocidadMaxima) {
        super(idAtraccion, nombre, capacidadMaxima, costoMantenimiento, anioInstalacion, fabricante);
        this.velocidadMaxima = velocidadMaxima;
    }

    public double getVelocidadMaxima() {
        return velocidadMaxima;
    }

    public void setVelocidadMaxima(double velocidadMaxima) {
        this.velocidadMaxima = velocidadMaxima;
    }

    @Override
    public String toString() 
    {
        return super.toString() + " | Mecanica | " + velocidadMaxima + " km/h";
    }
    
    
}
