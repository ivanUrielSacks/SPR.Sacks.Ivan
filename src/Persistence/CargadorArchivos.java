
package Persistence;

import Models.Fabricante;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;


public class CargadorArchivos 
{
    public static ArrayList<Fabricante> cargarFabricantes(String ruta) throws IOException, JsonSyntaxException
    {
        Gson gson = new Gson();
        Type tipoLista = new TypeToken<ArrayList<Fabricante>>(){}.getType();
        
        try(FileReader fr = new FileReader(ruta, StandardCharsets.UTF_8))
        {
            ArrayList<Fabricante> fabricantes = gson.fromJson(fr, tipoLista);
            return fabricantes != null ? fabricantes : new ArrayList<>();
        }
    }
    
}
