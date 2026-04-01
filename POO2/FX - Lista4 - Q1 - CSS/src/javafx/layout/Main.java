/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package javafx.layout;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        // Carregando o Formulário Principal do tipo VBox
        VBox mainPane = (VBox) FXMLLoader.load(getClass().getResource("FXMLVBoxMain.fxml"));
        // Adicionando o formulário dentro da Cena
        Scene scene = new Scene(mainPane);

        stage.setTitle("Sistema de Vendas - Múltiplos Formulários");
        stage.setScene(scene);
        //stage.setMaximized(true);    // Maximizando o formulário principal
        stage.setResizable(false);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }

}
