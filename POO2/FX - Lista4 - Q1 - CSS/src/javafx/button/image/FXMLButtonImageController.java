package javafx.button.image;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class FXMLButtonImageController implements Initializable {

    @FXML
    Button buttonImagemCodigo;

    @FXML
    Button buttonImagemCSS;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        Image image = new Image(getClass().getResourceAsStream("botao.jpg"));
        buttonImagemCodigo.setGraphic(new ImageView(image));
    }

}
