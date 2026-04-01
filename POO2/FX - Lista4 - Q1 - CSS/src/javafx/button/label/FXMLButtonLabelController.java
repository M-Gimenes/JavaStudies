package javafx.button.label;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class FXMLButtonLabelController implements Initializable {

    @FXML
    private Button button;
    
    @FXML
    private Label label;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
    }   
    
    @FXML
    public void clicarBotaoMostrarLabel(){
        this.label.setText("Clicou no botão!");
    }
    
}
