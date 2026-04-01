
import _Client.Client;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ListView;


public class FXML_BController implements Initializable {

    @FXML
    private ListView<Client> listViewClientes;
    private List<Client> listClientes;
    private ObservableList<Client> observableListClientes;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        carregarListViewClientes();
        // Listen acionado em quaisquer alterações na seleção de itens do ListView
        listViewClientes.getSelectionModel().selectedItemProperty().addListener(
                (observable, oldValue, newValue) -> selecionarItemListViewClientes(newValue));
    }

    public void carregarListViewClientes() {
        Client c1 = new Client("Rafael", "1111-2222");
        Client c2 = new Client("João", "3333-4444");
        listClientes = new ArrayList();
        listClientes.add(c1);
        listClientes.add(c2);
        observableListClientes = FXCollections.observableArrayList(listClientes);
        listViewClientes.setItems(observableListClientes);
    }

    public void selecionarItemListViewClientes(Client cliente) {
        System.out.println("Cliente selecionado: " + cliente.getNome());
    }

    public void removerItemListViewClientes() {
        Client cliente = listViewClientes.getSelectionModel().getSelectedItem();
        System.out.println("Cliente removido: " + cliente.getNome());
        listViewClientes.getItems().remove(cliente);
    }
}
