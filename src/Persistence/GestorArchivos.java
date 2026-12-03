
package Persistence;

import Models.Atraccion;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

public class GestorArchivos 
{
    private static final String  RUTA = "atracciones.bin";
    
    public static void guardar(ArrayList<Atraccion> atracciones)throws IOException
    {
        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(RUTA)))
        {
            oos.writeObject(atracciones);
        }
    }
    
    @SuppressWarnings("unchecked")
    public static ArrayList<Atraccion> cargar() throws IOException, ClassNotFoundException
    {
        File archivo = new File(RUTA);
        
        if(!archivo.exists())
        {
            return new ArrayList<>();
        }
        
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(archivo)))
        {
            return(ArrayList<Atraccion>)ois.readObject();
        }
    }
}
