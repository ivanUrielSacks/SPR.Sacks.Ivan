
package Models;

import java.io.Serializable;


public class Fabricante implements Serializable
{
    private static final long serialVersionUID = 1L;
    
    private int id;
    private String razonSocial;
    private String pais;
    private int anioFundacion;
    private String email;

    public Fabricante(int id, String razonSocial, String pais, int anioFundacion, String email) {
        this.id = id;
        this.razonSocial = razonSocial;
        this.pais = pais;
        this.anioFundacion = anioFundacion;
        this.email = email;
    }

 

    public int getId() {
        return id;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public String getPais() {
        return pais;
    }

    public int getAnioFundacion() {
        return anioFundacion;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return razonSocial + " (" + pais + ")";
    }
    
    
}
