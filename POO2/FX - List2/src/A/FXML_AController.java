package A;

import _Client.Client;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;


public class FXML_AController implements Initializable {

    @FXML
    private ComboBox<Client> comboBoxClientes;
    @FXML
    private Button buttonRemover;
    private List<Client> listClientes = new ArrayList<>();

    private ObservableList<Client> observableListClientes;

    @Override
    public void initialize(URL url, ResourceBundle rb) { //método executado no início
        carregarComboBoxClientes();
    }

    public void carregarComboBoxClientes() { //método para carregar o ComboBox
        Client c1 = new Client("Rafael", "1111-2222");
        Client c2 = new Client("João", "3333-4444");
        listClientes.add(c1);
        listClientes.add(c2);
        observableListClientes = FXCollections.observableArrayList(listClientes);

        comboBoxClientes.setItems(observableListClientes);
    }

    public void selecionarItemComboBoxClientes() {
        Client cliente = comboBoxClientes.getSelectionModel().getSelectedItem();
        System.out.println("Cliente selecionado: " + cliente.getNome());
    }

    public void removerItemComboBoxClientes() {
        Client cliente = comboBoxClientes.getSelectionModel().getSelectedItem();
        System.out.println("Cliente removido: " + cliente.getNome());
        comboBoxClientes.getItems().remove(cliente);
    }

}
