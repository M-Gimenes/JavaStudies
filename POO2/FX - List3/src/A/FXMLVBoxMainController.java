package A;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.control.MenuItem;
import javafx.scene.layout.AnchorPane;

public class FXMLVBoxMainController implements Initializable {

    @FXML
    private MenuItem menuItemRelatoriosVendasPorMes;
    @FXML
    private AnchorPane anchorPane;
    @FXML
    private MenuItem menuItemCadastroClientes;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
    }

    public void carregarFXMLVBoxCadastrosClientes() throws IOException {
        AnchorPane a = (AnchorPane) FXMLLoader.load(getClass().getResource("FXMLAnchorPaneCadastrosClientes.fxml"));
        anchorPane.getChildren().setAll(a);
    }

    public void carregarFXMLAnchorPaneRelatoriosVendasPorMes() throws IOException {
        AnchorPane a = (AnchorPane) FXMLLoader.load(getClass().getResource("FXMLAnchorPaneRelatoriosVendasPorMes.fxml"));
        anchorPane.getChildren().setAll(a);
    }
}
