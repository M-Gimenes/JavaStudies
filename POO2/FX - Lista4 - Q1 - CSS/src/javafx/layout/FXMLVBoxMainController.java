package javafx.layout;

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
    private MenuItem menuItemCadastrosClientes;

    @FXML
    private MenuItem menuItemRelatoriosVendasPorMes;

    @FXML
    private AnchorPane anchorPane;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    } 

    @FXML
    public void carregarFXMLVBoxCadastrosClientes() throws IOException {
        AnchorPane a = (AnchorPane) FXMLLoader.load(getClass().getResource("FXMLAnchorPaneCadastrosClientes.fxml"));
        //Atualiza o componente visual AnchorPane do VBox com um novo FXML
        anchorPane.getChildren().setAll(a);
    }
    
    @FXML
    public void carregarFXMLAnchorPaneRelatoriosVendasPorMes() throws IOException {
        AnchorPane a = (AnchorPane) FXMLLoader.load(getClass().getResource("FXMLAnchorPaneRelatoriosVendasPorMes.fxml"));
        //Atualiza o componente visual AnchorPane do VBox com um novo FXML
        anchorPane.getChildren().setAll(a);
    }
}
