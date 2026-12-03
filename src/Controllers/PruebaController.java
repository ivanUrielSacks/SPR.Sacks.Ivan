/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package Controllers;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.Initializable;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class PruebaController
{
    @FXML
    private TextField txtNombre;

    @FXML
    private Label lblResultado;

    @FXML
    private void saludar()
    {
        lblResultado.setText("Hola, " + txtNombre.getText());
    }
}
