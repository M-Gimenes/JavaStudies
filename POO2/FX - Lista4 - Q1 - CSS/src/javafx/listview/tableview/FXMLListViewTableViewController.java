package javafx.listview.tableview;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.model.Cliente;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class FXMLListViewTableViewController implements Initializable {

    @FXML
    private ListView<Cliente> listViewClientes;

    @FXML
    private TableView<Cliente> tableViewClientes;

    @FXML
    private TableColumn<Cliente, String> tableColumnClienteNome;

    @FXML
    private TableColumn<Cliente, String> tableColumnClienteTelefone;

    @FXML
    private Button buttonRemoverTableView;

    @FXML
    private Button buttonRemoverListView;

    private List<Cliente> listClientes;
    
    ObservableList<Cliente> observableListClientes;

    @FXML
    public void carregarTableViewClientes() {
        tableColumnClienteNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        tableColumnClienteTelefone.setCellValueFactory(new PropertyValueFactory<>("telefone"));

        Cliente c1 = new Cliente("Rafael", "1111-2222");
        Cliente c2 = new Cliente("João", "3333-4444");

        listClientes = new ArrayList<>();
        listClientes.add(c1);
        listClientes.add(c2);
        
        observableListClientes = FXCollections.observableArrayList(listClientes);

        tableViewClientes.setItems(observableListClientes);
        listViewClientes.setItems(observableListClientes);
    }

    @FXML
    public void selecionarItemListViewClientes(Cliente cliente) {
        if (cliente != null) {
            System.out.println("Cliente selecionado no ListView: " + cliente.getNome());
        } else {
            System.out.println("Cliente NULL!");
        }
    }

    @FXML
    public void removerItemListViewClientes() {
        Cliente c = listViewClientes.getSelectionModel().getSelectedItem();
        System.out.println("Cliente removido do ListView: " + c.getNome());
        listViewClientes.getItems().remove(c);
    }

    @FXML
    public void selecionarItemTableViewClientes(Cliente cliente) {
        if (cliente != null) {
            System.out.println("Cliente selecionado no TableView: " + cliente.getNome());
        } else {
            System.out.println("Cliente NULL!");
        }
    }

    @FXML
    public void removerItemTableViewClientes() {
        Cliente c = tableViewClientes.getSelectionModel().getSelectedItem();
        System.out.println("Cliente removido do TableView: " + c.getNome());
        tableViewClientes.getItems().remove(c);
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        carregarTableViewClientes();

        // Listen acionado diante de quaisquer alterações na seleção de itens do ListView
        listViewClientes.getSelectionModel().selectedItemProperty().addListener(
                (observable, oldValue, newValue) -> selecionarItemListViewClientes(newValue));

        // Listen acionado diante de quaisquer alterações na seleção de itens do TableView
        tableViewClientes.getSelectionModel().selectedItemProperty().addListener(
                (observable, oldValue, newValue) -> selecionarItemTableViewClientes(newValue));
    }

}
