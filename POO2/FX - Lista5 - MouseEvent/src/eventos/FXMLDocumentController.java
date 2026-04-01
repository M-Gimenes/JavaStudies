/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package eventos;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;

/**
 *
 * @author ravar
 */
public class FXMLDocumentController implements Initializable {

    private Label label;
    @FXML
    private Label label1;
    @FXML
    private Label label2;
    @FXML
    private Label label3;

    @FXML
    private void handleLabels(MouseEvent event) {
        Label clickedLabel = (Label) event.getSource();
        String text = clickedLabel.getText();
        
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Label");
        alert.setHeaderText("Label Clicado!");
        alert.setContentText(text);
        alert.show();
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }

}
