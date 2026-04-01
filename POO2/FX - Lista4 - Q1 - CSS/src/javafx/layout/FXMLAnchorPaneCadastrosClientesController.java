package javafx.layout;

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
import javafx.scene.control.Label;
import javafx.scene.control.SplitPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class FXMLAnchorPaneCadastrosClientesController implements Initializable {

    
    @FXML
    private TableView<Cliente> tableViewClientes;

    @FXML
    private TableColumn<Cliente, String> tableColumnClienteNome;

    @FXML
    private TableColumn<Cliente, String> tableColumnClienteTelefone;
    
    @FXML
    private Button buttonInserir;
    
    @FXML
    private Button buttonAlterar;
    
    @FXML
    private Button buttonRemover;
    
    @FXML
    private Label labelClienteNome;
    
    @FXML
    private Label labelClienteTelefone;
    
    @FXML
    private SplitPane splitPane;

    private List<Cliente> listClientes;
    
    private ObservableList<Cliente> observableListClientes;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        //SplitPane.setResizableWithParent(splitPane, Boolean.TRUE);
        carregarTableViewClientes();
        
        // Listen acionado diante de quaisquer alterações na seleção de itens do TableView
        tableViewClientes.getSelectionModel().selectedItemProperty().addListener(
                (observable, oldValue, newValue) -> selecionarItemTableViewClientes(newValue));
    }

    public void carregarTableViewClientes() {
        tableColumnClienteNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        tableColumnClienteTelefone.setCellValueFactory(new PropertyValueFactory<>("telefone"));

        Cliente c1 = new Cliente("Rafael", "1111-2222");
        Cliente c2 = new Cliente("João", "3333-4444");

        listClientes = new ArrayList();
        listClientes.add(c1);
        listClientes.add(c2);

        observableListClientes = FXCollections.observableArrayList(listClientes);
        tableViewClientes.setItems(observableListClientes);
    }    
    
    public void selecionarItemTableViewClientes(Cliente cliente) {
        if (cliente != null) {
            labelClienteNome.setText(cliente.getNome());
            labelClienteTelefone.setText(cliente.getTelefone());
        } else {
            labelClienteNome.setText("");
            labelClienteTelefone.setText("");
        }
    }
    
    
}
