package B;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;

public class FXML_BController implements Initializable {
     
    @FXML
    private Button button;
    
    @FXML
    public void HandleButtonAction(ActionEvent event){
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("This is the title of the Alert");
        alert.setHeaderText("This is the Alert header");
        alert.setContentText("You clicked the button");
        alert.show();
    }
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    
    
}
