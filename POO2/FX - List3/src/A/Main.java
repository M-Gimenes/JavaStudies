package A;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


public class Main extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        VBox mainPane = (VBox) FXMLLoader.load(getClass().getResource("FXMLVBoxMain.fxml"));
        Scene scene = new Scene(mainPane);
        stage.setTitle("Sistema de Vendas - Múltiplos Formulários");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
