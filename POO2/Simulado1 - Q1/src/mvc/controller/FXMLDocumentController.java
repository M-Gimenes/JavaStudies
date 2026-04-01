package mvc.controller;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ListView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import mvc.model.domain.Aluno;

public class FXMLDocumentController implements Initializable {
    
    @FXML
    private TableView<Aluno> tableView;
    @FXML
    private TableColumn<Aluno, String> tableViewNome;
    @FXML
    private TableColumn<Aluno, String> tableViewMatricula;
    @FXML
    private TableColumn<Aluno, Integer> tableViewIdade;
    @FXML
    private ListView<Aluno> listView;
   
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        Aluno a1 = new Aluno("Matheus", "123", 22);
        Aluno a2 = new Aluno("Emanuelly", "234", 22);
        Aluno a3 = new Aluno("Henrique", "345", 19);
        
        carregarTableView();
        
        tableView.getItems().add(a1);
        tableView.getItems().add(a2);
        tableView.getItems().add(a3);
    }    
    
    public void carregarTableView() {
        tableViewNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        tableViewMatricula.setCellValueFactory(new PropertyValueFactory<>("matricula"));
        tableViewIdade.setCellValueFactory(new PropertyValueFactory<>("idade"));
    }
    
    public void handleButtonAdicionar() {
        Aluno aluno = tableView.getSelectionModel().getSelectedItem();
        if (aluno != null) {
            tableView.getItems().remove(aluno);
            listView.getItems().add(aluno);
        } else {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Erro");
            alert.setHeaderText("Erro");
            alert.setContentText("Por favor, escolha um aluno na Tabela");
            alert.show();
        }
    }
    
    public void handleButtonRemover() {
        Aluno aluno = listView.getSelectionModel().getSelectedItem();
        if (aluno != null) {
            listView.getItems().remove(aluno);
            tableView.getItems().add(aluno);
        } else {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Erro");
            alert.setHeaderText("Erro");
            alert.setContentText("Por favor, escolha um aluno na Lista");
            alert.show();
        }
    }
    
}
