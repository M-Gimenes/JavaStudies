/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package javafx.listview;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.model.Cliente;
import javafx.scene.control.ListView;

/**
 *
 * @author Rafael
 */
public class FXMLListViewController implements Initializable {

    @FXML
    private ListView<Cliente> listViewClientes;

    private List<Cliente> listClientes;

    private ObservableList<Cliente> observableListClientes;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        carregarListViewClientes();

        // Listen acionado diante de quaisquer alterações na seleção de itens do ListView
        listViewClientes.getSelectionModel().selectedItemProperty().addListener(
                (observable, oldValue, newValue) -> selecionarItemListViewClientes(newValue));
    }

    public void carregarListViewClientes() {
        Cliente c1 = new Cliente("Rafael", "1111-2222");
        Cliente c2 = new Cliente("João", "3333-4444");

        listClientes = new ArrayList();
        listClientes.add(c1);
        listClientes.add(c2);

        observableListClientes = FXCollections.observableArrayList(listClientes);
        listViewClientes.setItems(observableListClientes);
    }

    public void clicarMouseItemListViewClientes() {
        Cliente cliente = listViewClientes.getSelectionModel().getSelectedItem();
        System.out.println("Cliente selecionado pelo Mouse do ListView: " + cliente.getNome());
    }

    public void selecionarItemListViewClientes(Cliente cliente) {
        if (cliente != null) {
            System.out.println("Cliente selecionado no ListView: " + cliente.getNome());
        } else {
            System.out.println("Cliente NULL!");
        }
    }

    public void removerItemListViewClientes() {
        Cliente cliente = listViewClientes.getSelectionModel().getSelectedItem();
        System.out.println("Cliente removido do ListView: " + cliente.getNome());
        listViewClientes.getItems().remove(cliente);
    }

    public void imprimirObservableList() {
        System.out.println("Observable List");
        for (Cliente cliente : observableListClientes) {
            System.out.println("Nome: " + cliente.getNome());
        }
    }

}
