/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package javafx.layout;

import java.io.IOException;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
    
    private static Scene scene;

    @Override
    public void start(Stage stage) throws Exception {
        Parent mainPane = FXMLLoader.load(getClass().getResource("FXMLAnchorPaneLogin.fxml"));
        // Adicionando o formulário dentro da Cena
        scene = new Scene(mainPane);

        stage.setTitle("Trabalhando com Layouts - Questão 02");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }
    
    static void setRoot(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource(fxml + ".fxml"));
        scene.setRoot(fxmlLoader.load());
    }
    
    public static void main(String[] args) {
        launch(args);
    }

}
