/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package C;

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
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class FXML_CController implements Initializable {

    @FXML
    private TableView<Client> tableViewClientes;
    @FXML
    private TableColumn<Client, String> tableColumnClienteNome;
    @FXML
    private TableColumn<Client, String> tableColumnClienteTelefone;

    @FXML
    private Button buttonRemover;
    private List<Client> listClientes;

    private ObservableList<Client> observableListClientes;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        carregarTableViewClientes();

        // Listen acionado para quaisquer alterações na seleção de itens do TableView
        tableViewClientes.getSelectionModel().selectedItemProperty().addListener(
                (observable, oldValue, newValue) -> selecionarItemTableViewClientes(newValue));
    }

    //Carregando a Table View de Clientes
    public void carregarTableViewClientes() {
        // Configurando as colunas do TableView
        tableColumnClienteNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        tableColumnClienteTelefone.setCellValueFactory(new PropertyValueFactory<>("telefone"));
        Client c1 = new Client("Rafael", "1111-2222");
        Client c2 = new Client("João", "3333-4444");
        listClientes = new ArrayList();
        listClientes.add(c1);
        listClientes.add(c2);
        observableListClientes = FXCollections.observableArrayList(listClientes);
        tableViewClientes.setItems(observableListClientes);
    }

    public void selecionarItemTableViewClientes(Client cliente) {
        System.out.println("Cliente selecionado: " + cliente.getNome());
    }

    public void removerItemTableViewClientes() {
        Client cliente = tableViewClientes.getSelectionModel().getSelectedItem();
        System.out.println("Cliente removido: " + cliente.getNome());
        tableViewClientes.getItems().remove(cliente);
    }

}
