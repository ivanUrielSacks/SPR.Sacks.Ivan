package Controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class CostoTotalController
{
    @FXML private Label lblCostoTotal;

    public void setCosto(double costo)
    {
        lblCostoTotal.setText(String.format("$ %.2f", costo));
    }

    @FXML
    private void cerrar()
    {
        ((Stage) lblCostoTotal.getScene().getWindow()).close();
    }
}