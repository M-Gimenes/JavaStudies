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
    public void carregarFXMLAnchorPaneA() throws IOException {
        AnchorPane a = (AnchorPane) FXMLLoader.load(getClass().getResource("FXMLAnchorPaneA.fxml"));
        anchorPane.getChildren().setAll(a);
    }
    
    @FXML
    public void carregarFXMLAnchorPaneB() throws IOException {
        AnchorPane a = (AnchorPane) FXMLLoader.load(getClass().getResource("FXMLAnchorPaneB.fxml"));
        anchorPane.getChildren().setAll(a);
    }
}
