package Controllers;

import Exceptions.DatoInvalidoException;
import Models.Atraccion;
import Models.AtraccionAcuatica;
import Models.AtraccionMecanica;
import Models.Fabricante;
import java.util.ArrayList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class ModificarController
{
    @FXML private TextField txtId;
    @FXML private TextField txtNombre;
    @FXML private TextField txtCapacidad;
    @FXML private TextField txtCosto;
    @FXML private TextField txtAnio;
    @FXML private ComboBox<Fabricante> cmbFabricante;
    @FXML private Label lblVelocidad;
    @FXML private TextField txtVelocidad;
    @FXML private Label lblProfundidad;
    @FXML private TextField txtProfundidad;

    private Atraccion atraccion;
    private boolean modificado = false;

    public void setDatos(Atraccion atraccion, ArrayList<Fabricante> fabricantes)
    {
        this.atraccion = atraccion;

        cmbFabricante.getItems().addAll(fabricantes);
        for (Fabricante f : fabricantes)
        {
            if (f.getId() == atraccion.getFabricante().getId())   // se compara por id
            {
                cmbFabricante.setValue(f);
            }
        }

        txtId.setText(String.valueOf(atraccion.getIdAtraccion()));
        txtId.setDisable(true);                                    // el id no se modifica
        txtNombre.setText(atraccion.getNombre());
        txtCapacidad.setText(String.valueOf(atraccion.getCapacidadMaxima()));
        txtCosto.setText(String.valueOf(atraccion.getCostoMantenimiento()));
        txtAnio.setText(String.valueOf(atraccion.getAnioInstalacion()));

        boolean mecanica = atraccion instanceof AtraccionMecanica;
        lblVelocidad.setVisible(mecanica);
        txtVelocidad.setVisible(mecanica);
        lblProfundidad.setVisible(!mecanica);
        txtProfundidad.setVisible(!mecanica);

        if (mecanica)
        {
            txtVelocidad.setText(String.valueOf(((AtraccionMecanica) atraccion).getVelocidadMaxima()));
        }
        else
        {
            txtProfundidad.setText(String.valueOf(((AtraccionAcuatica) atraccion).getProfundidadMaxima()));
        }
    }

    public boolean isModificado()
    {
        return modificado;
    }

    @FXML
    private void guardarCambios()
    {
        try
        {
            String nombre = txtNombre.getText().trim();
            Fabricante fabricante = cmbFabricante.getValue();

            if (nombre.isEmpty())
            {
                throw new DatoInvalidoException("El nombre no puede estar vacío");
            }
            if (fabricante == null)
            {
                throw new DatoInvalidoException("Elegí un fabricante de la lista");
            }

            int capacidad = leerEntero(txtCapacidad.getText(), "capacidad");
            int anio = leerEntero(txtAnio.getText(), "año de instalación");
            double costo = leerDecimal(txtCosto.getText(), "costo de mantenimiento");

            if (capacidad <= 0)
            {
                throw new DatoInvalidoException("La capacidad debe ser mayor a 0");
            }
            if (costo < 0)
            {
                throw new DatoInvalidoException("El costo no puede ser negativo");
            }

            double extra;
            if (atraccion instanceof AtraccionMecanica)
            {
                extra = leerDecimal(txtVelocidad.getText(), "velocidad máxima");
            }
            else
            {
                extra = leerDecimal(txtProfundidad.getText(), "profundidad máxima");
            }

            // recién acá, con todo validado, se modifica el objeto
            atraccion.setNombre(nombre);
            atraccion.setCapacidadMaxima(capacidad);
            atraccion.setCostoMantenimiento(costo);
            atraccion.setAnioInstalacion(anio);
            atraccion.setFabricante(fabricante);

            if (atraccion instanceof AtraccionMecanica)
            {
                ((AtraccionMecanica) atraccion).setVelocidadMaxima(extra);
            }
            else
            {
                ((AtraccionAcuatica) atraccion).setProfundidadMaxima(extra);
            }

            modificado = true;
            cerrar();
        }
        catch (DatoInvalidoException e)
        {
            Alert alerta = new Alert(AlertType.WARNING);
            alerta.setTitle("Dato inválido");
            alerta.setHeaderText(null);
            alerta.setContentText(e.getMessage());
            alerta.showAndWait();
        }
    }

    @FXML
    private void cancelar()
    {
        cerrar();
    }

    private void cerrar()
    {
        ((Stage) txtNombre.getScene().getWindow()).close();
    }

    private int leerEntero(String texto, String campo) throws DatoInvalidoException
    {
        try
        {
            return Integer.parseInt(texto.trim());
        }
        catch (NumberFormatException e)
        {
            throw new DatoInvalidoException("El campo " + campo + " debe ser un número entero");
        }
    }

    private double leerDecimal(String texto, String campo) throws DatoInvalidoException
    {
        try
        {
            return Double.parseDouble(texto.trim());
        }
        catch (NumberFormatException e)
        {
            throw new DatoInvalidoException("El campo " + campo + " debe ser un número (ej: 3.5)");
        }
    }
}