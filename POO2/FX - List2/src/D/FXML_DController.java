/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package D;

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
import javafx.scene.control.ListView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

/**
 * FXML Controller class
 *
 * @author Matheus
 */
public class FXML_DController implements Initializable {

    @FXML
    private ListView<Client> listView;
    @FXML
    private TableView<Client> tableView;
    @FXML
    private Button buttonList;
    @FXML
    private Button buttonTable;
    @FXML
    private TableColumn<Client, String> tableViewNames;
    @FXML
    private TableColumn<Client, String> tableViewFone;
    
    private List<Client> listClientes;
    private ObservableList<Client> observableListClientes;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        createClients();
        carregarTableView();
        carregarListView();

        tableView.getSelectionModel().selectedItemProperty().addListener(
                (observable, oldValue, newValue) -> selecionarItemTableViewClientes(newValue));
        
        listView.getSelectionModel().selectedItemProperty().addListener(
                (observable, oldValue, newValue) -> selecionarItemListViewClientes(newValue));
    }

    public void createClients(){
        Client c1 = new Client("Rafael", "1111-2222");
        Client c2 = new Client("João", "3333-4444");
        listClientes = new ArrayList();
        listClientes.add(c1);
        listClientes.add(c2);
        observableListClientes = FXCollections.observableArrayList(listClientes);
    }
    //Carregando a Table View de Clientes
    public void carregarTableView() {
        // Configurando as colunas do TableView
        tableViewNames.setCellValueFactory(new PropertyValueFactory<>("nome"));
        tableViewFone.setCellValueFactory(new PropertyValueFactory<>("telefone"));
        tableView.setItems(observableListClientes);
    }

    public void selecionarItemTableViewClientes(Client cliente) {
        System.out.println("Cliente selecionado: " + cliente.getNome());
    }

    public void removerItemTableViewClientes() {
        Client cliente = tableView.getSelectionModel().getSelectedItem();
        System.out.println("Cliente removido: " + cliente.getNome());
        tableView.getItems().remove(cliente);
    }    
    
    public void carregarListView() {
        listView.setItems(observableListClientes);
    }

    public void selecionarItemListViewClientes(Client cliente) {
        System.out.println("Cliente selecionado: " + cliente.getNome());
    }

    public void removerItemListViewClientes() {
        Client cliente = listView.getSelectionModel().getSelectedItem();
        System.out.println("Cliente removido: " + cliente.getNome());
        listView.getItems().remove(cliente);
    }
    
}
