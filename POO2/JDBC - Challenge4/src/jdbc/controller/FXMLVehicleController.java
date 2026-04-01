package jdbc.controller;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import jdbc.model.dao.VehicleDAO;
import jdbc.model.domain.Vehicle;

public class FXMLVehicleController implements Initializable {

    @FXML
    private TextField textFieldBrand;
    @FXML
    private TextField textFieldModel;
    @FXML
    private TextField textFieldPrice;
    @FXML
    private Button buttonInsert;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }
       
    @FXML
    private void handleButtonInsert(){
        Vehicle vehicle = new Vehicle();
        vehicle.setBrand(textFieldBrand.getText());
        vehicle.setModel(textFieldModel.getText());
        vehicle.setPrice(Float.parseFloat(textFieldPrice.getText()));
        
        VehicleDAO vehicleDAO = new VehicleDAO();
        vehicleDAO.insert(vehicle);
        
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Veículo");
        alert.setHeaderText("Cadastro de veículo");
        alert.setContentText("Veículo inserido com sucesso!");
        alert.show();
    }
    
}
