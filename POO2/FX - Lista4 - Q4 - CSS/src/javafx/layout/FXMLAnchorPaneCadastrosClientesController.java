package javafx.layout;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

public class FXMLAnchorPaneCadastrosClientesController implements Initializable {

    
    
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
    }
    
    @FXML
    public void handleButtonInserir() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("FXMLAnchorPaneCadastrosClientesDialog.fxml"));
        
        Stage stageDialog = new Stage();
        stageDialog.setTitle("Cadastro");

        Scene scene = new Scene(fxmlLoader.load(), 316, 250);
        // stageDialog.initStyle(StageStyle.UNDECORATED);
        stageDialog.setScene(scene);
        stageDialog.show();
        
    }

     
    
    
    
    
}
