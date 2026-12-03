package Controllers;

import java.util.ArrayList;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.stage.Stage;

public class AltaCapacidadController
{
    @FXML private ListView<String> lstAltaCapacidad;

    public void setLineas(ArrayList<String> lineas)
    {
        lstAltaCapacidad.getItems().addAll(lineas);
    }

    @FXML
    private void cerrar()
    {
        ((Stage) lstAltaCapacidad.getScene().getWindow()).close();
    }
}