package Persistence;

import Models.Atraccion;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class ExportadorTxt
{
    private static final String RUTA = "alta_capacidad.txt";

    public static int exportar(ArrayList<Atraccion> atracciones, int umbral) throws IOException
    {
        int cantidad = 0;

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(RUTA)))
        {
            for (Atraccion a : atracciones)
            {
                if (a.getCapacidadMaxima() > umbral)
                {
                    bw.write(a.toString());
                    bw.newLine();
                    cantidad++;
                }
            }
        }
        return cantidad;
    }

    public static ArrayList<String> leer() throws IOException
    {
        ArrayList<String> lineas = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(RUTA)))
        {
            String linea;
            while ((linea = br.readLine()) != null)
            {
                lineas.add(linea);
            }
        }
        return lineas;
    }
}