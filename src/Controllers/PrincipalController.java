
package Controllers;

import Exceptions.AtraccionDuplicadaException;
import Exceptions.DatoInvalidoException;
import Models.Atraccion;
import Models.AtraccionAcuatica;
import Models.AtraccionMecanica;
import Models.Fabricante;
import Models.Parque;
import Persistence.CargadorArchivos;
import Persistence.GestorArchivos;
import com.google.gson.JsonSyntaxException;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import java.util.ArrayList;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ButtonType;
import javafx.stage.Modality;
import javafx.stage.Stage;
import Persistence.ExportadorTxt;

public class PrincipalController implements Initializable 
{
    @FXML 
    private TextField txtId;
    
    @FXML 
    private TextField txtNombre;
    @FXML 
    private TextField txtCapacidad;
    @FXML 
    private TextField txtCosto;
    @FXML 
    private TextField txtAnio;
    @FXML 
    private ComboBox<Fabricante> cmbFabricante;
    @FXML 
    private ComboBox<String> cmbTipo;
    @FXML 
    private Label lblVelocidad;
    @FXML 
    private TextField txtVelocidad;
    @FXML 
    private Label lblProfundidad;
    @FXML 
    private TextField txtProfundidad;
    @FXML 
    private ListView<Atraccion> lstAtracciones;
    
    private Parque parque = new Parque();
    
    @FXML
    private void modificarAtraccion()
    {
        Atraccion seleccionada = lstAtracciones.getSelectionModel().getSelectedItem();

        if (seleccionada == null)
        {
            mostrarAlerta(AlertType.WARNING, "Sin selección", "Seleccioná una atracción de la lista");
            return;
        }

        try
        {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/Views/Modificar.fxml"));
            Parent root = loader.load();

            ModificarController controlador = loader.getController();
            controlador.setDatos(seleccionada, new ArrayList<>(cmbFabricante.getItems()));

            Stage stage = new Stage();
            stage.setTitle("Modificar atracción");
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setScene(new Scene(root));
            stage.showAndWait();

            if (controlador.isModificado())
            {
                lstAtracciones.refresh();
                GestorArchivos.guardar(parque.getAtracciones());
            }
        }
        catch (IOException e)
        {
            mostrarAlerta(AlertType.ERROR, "Error", "No se pudo modificar: " + e.getMessage());
        }
    }
    @FXML
    private void eliminarAtraccion()
    {
        Atraccion seleccionada = lstAtracciones.getSelectionModel().getSelectedItem();

        if (seleccionada == null)
        {
            mostrarAlerta(AlertType.WARNING, "Sin selección",
                    "Seleccioná una atracción de la lista");
            return;
        }

        Alert confirmacion = new Alert(AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar eliminación");
        confirmacion.setHeaderText(null);
        confirmacion.setContentText("¿Eliminar la atracción \"" + seleccionada.getNombre() + "\"?");
        if (confirmacion.showAndWait().orElse(ButtonType.CANCEL) != ButtonType.OK)
        {
            return;
        }

        try
        {
            boolean eliminada = parque.eliminar(seleccionada);   
            if (!eliminada)
            {
                mostrarAlerta(AlertType.WARNING, "No eliminada",
                        "La atracción ya no estaba en el parque");
                return;
            }

            lstAtracciones.getItems().removeIf(
                    a -> a.getIdAtraccion() == seleccionada.getIdAtraccion());
            lstAtracciones.getSelectionModel().clearSelection();

            GestorArchivos.guardar(parque.getAtracciones());

            mostrarAlerta(AlertType.INFORMATION, "Eliminada",
                    "La atracción se eliminó correctamente");
        }
        catch (IOException e)
        {
            mostrarAlerta(AlertType.ERROR, "Error",
                    "No se pudo guardar la eliminación: " + e.getMessage());
        }
    }
    @FXML
    private void exportarAltaCapacidad()
    {
        try
        {
            int cantidad = ExportadorTxt.exportar(parque.getAtracciones(), 50);

            if (cantidad == 0)
            {
                mostrarAlerta(AlertType.INFORMATION, "Exportar", "Ninguna atracción supera las 50 personas");
            }
            else
            {
                mostrarAlerta(AlertType.INFORMATION, "Exportar", "Se exportaron " + cantidad + " atracciones");
            }
        }
        catch (IOException e)
        {
            mostrarAlerta(AlertType.ERROR, "Error", "No se pudo exportar: " + e.getMessage());
        }
    }
        @FXML
        private void verAltaCapacidad()
        {
        try
        {
            ArrayList<String> lineas = ExportadorTxt.leer();

        if (lineas.isEmpty())
        {
            mostrarAlerta(AlertType.INFORMATION, "Alta capacidad", "El archivo está vacío. Primero exportá las atracciones");
            return;
        }

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/Views/AltaCapacidad.fxml"));
            Parent root = loader.load();

            AltaCapacidadController controlador = loader.getController();
            controlador.setLineas(lineas);

            Stage stage = new Stage();
            stage.setTitle("Atracciones de alta capacidad");
            stage.setScene(new Scene(root));
            stage.show();
        }
        catch (IOException e)
        {
            mostrarAlerta(AlertType.ERROR, "Error", "No se pudo leer el archivo. ¿Ya exportaste? " + e.getMessage());
        }
}

    @FXML
    private void verCostoTotal()
    {
        try
        {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/Views/CostoTotal.fxml"));
            Parent root = loader.load();

            CostoTotalController controlador = loader.getController();
            controlador.setCosto(parque.calcularCostoTotal());

            Stage stage = new Stage();
            stage.setTitle("Costo total de mantenimiento");
            stage.setScene(new Scene(root));
            stage.show();
        }
        catch (IOException e)
        {
            mostrarAlerta(AlertType.ERROR, "Error", "No se pudo abrir la ventana: " + e.getMessage());
        }
    }

        


    @Override
    public void initialize(URL url, ResourceBundle rb) 
    {
        cmbTipo.getItems().add("Mecanica");
        cmbTipo.getItems().add("Acuatica");
        mostrarCamposDelTipo(null);
        
        try
        {
            cmbFabricante.getItems().addAll(CargadorArchivos.cargarFabricantes("fabricantes.json"));
        }
        catch(IOException | JsonSyntaxException e)
        {
            mostrarAlerta(AlertType.ERROR, "Error", "No se pudo leer fabricantes.json " + e.getMessage());
        }
        
        try
        {
            parque.setAtracciones(GestorArchivos.cargar());
            lstAtracciones.getItems().addAll(parque.getAtracciones());
        }
        catch(IOException | ClassNotFoundException e)
        {
            mostrarAlerta(AlertType.ERROR, "Error", "No se pudieron cargar las atracciones: "
                    + e.getMessage());
        }
    }    
    
    @FXML
    private void tipoSeleccionado()
    {
        mostrarCamposDelTipo(cmbTipo.getValue());
    }
    
    private void mostrarCamposDelTipo(String tipo)
    {
        boolean mecanica = "Mecanica".equals(tipo);
        boolean acuatica = "Acuatica".equals(tipo);
        
        lblVelocidad.setVisible(mecanica);
        txtVelocidad.setVisible(mecanica);
        lblProfundidad.setVisible(acuatica);
        txtProfundidad.setVisible(acuatica);
    }
    
    @FXML
    private void agregarAtraccion()
    {
        try
        {
            String nombre = txtNombre.getText().trim();
            Fabricante fabricante = cmbFabricante.getValue();
            String tipo = cmbTipo.getValue();
            
            if(nombre.isEmpty())
            {
                throw new DatoInvalidoException("El nombre no puede estar vacio.");
            }
            if(fabricante == null)
            {
                throw new DatoInvalidoException("Elegi un fabricante de la lista");
            }
            if(tipo == null)
            {
                throw new DatoInvalidoException("Elegi el tipo: acuatica o mecanica");
            }
            
            int id = leerEntero(txtId.getText(), "id");
            int capacidad = leerEntero(txtCapacidad.getText(), "capacidad");
            int anio = leerEntero(txtAnio.getText(), "ano de instalacion");
            double costo = leerDecimal(txtCosto.getText(), "costo de mantenimiento");
            
            if(capacidad <= 0)
            {
                throw new DatoInvalidoException("La capacidad debe ser mayor a 0");
            }
            if(capacidad < 0)
            {
                throw new DatoInvalidoException("El costo de mantenimiento no puede ser negativo");
            }
            
            Atraccion atraccion;
            
            if(tipo.equals("Mecanica"))
            {
                double velocidad = leerDecimal(txtVelocidad.getText(), "velocidad maxima");
                atraccion = new AtraccionMecanica(id, nombre, capacidad, costo, anio, fabricante, velocidad);
            }
            else
            {
                double profundidad = leerDecimal(txtProfundidad.getText(), "profundidad maxima");
                atraccion = new AtraccionAcuatica(id, nombre, capacidad, costo, anio, fabricante, profundidad);
        }
            
            parque.agregar(atraccion);
            lstAtracciones.getItems().add(atraccion);
            GestorArchivos.guardar(parque.getAtracciones());
            limpiarCampos();
        }
        catch(DatoInvalidoException e)
        {
            mostrarAlerta(AlertType.WARNING, "Dato invalido", e.getMessage());
        }
        catch(AtraccionDuplicadaException e)
        {
            mostrarAlerta(AlertType.ERROR, "Atraccion duplicada", e.getMessage());
        }
        catch(IOException e)
        {
            mostrarAlerta(AlertType.ERROR, "Error", "No se pudo guardar: " + e.getMessage());
        }
    
    }
    
    private int leerEntero(String texto, String campo)throws DatoInvalidoException
    {
        try
        {
            return Integer.parseInt(texto.trim());
        }
        catch(NumberFormatException e)
        {
            throw new DatoInvalidoException("El campo " + campo + " debe ser un numero entero");
        }

    }
    private double leerDecimal(String texto, String campo)throws DatoInvalidoException
    {
        try
        {
            return Double.parseDouble(texto.trim());
        }
        catch(NumberFormatException e)
        {
            throw new DatoInvalidoException("El campo " + campo + " debe ser un numero decimal Ej: 3.5");
        }

    }
    
    private void limpiarCampos()
    {
        txtId.clear();
        txtNombre.clear();
        txtCapacidad.clear();
        txtCosto.clear();
        txtAnio.clear();
        txtVelocidad.clear();
        txtProfundidad.clear();
        cmbFabricante.setValue(null);
        cmbTipo.setValue(null);
        mostrarCamposDelTipo(null);
    }
    
    private void mostrarAlerta(AlertType tipo, String titulo, String mensaje)
    {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
        
    }
}