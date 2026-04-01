package C;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class FXML_CController implements Initializable {

    @FXML
    private TextField textName;
    @FXML
    private TextField textAge;
    @FXML
    private Label labelName;
    @FXML
    private Label labelAge;
    @FXML
    private Button buttonSubmit;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    
     
    @FXML
    public void HandleButtonSubmit(ActionEvent event){
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Client register");
        alert.setHeaderText("Informations about register");
        alert.setContentText("Client " + textName.getText() + ", " + textAge.getText() + " years old was successfully registered");
        alert.show();
    }
    
}
