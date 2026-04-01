package jdbc.model.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import jdbc.model.domain.Vehicle;

public class VehicleDAO {

    private Connection connection;

    public VehicleDAO() {
        try {
            Class.forName("org.apache.derby.jdbc.ClientDriver");

            String DATABASE_URL = "jdbc:derby://localhost:1527/concessionaria";
            String usuario = "adm";
            String senha = "123";
            this.connection = DriverManager.getConnection(DATABASE_URL, usuario, senha);
        } catch (ClassNotFoundException | SQLException ex) {
            Logger.getLogger(VehicleDAO.class.getName()).log(Level.SEVERE, null, ex);
        }

    }

    public List<Vehicle> getAll() {
        String sql = "SELECT * FROM vehicle";
        List<Vehicle> data = new ArrayList<>();
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Vehicle vehicle = new Vehicle();
                vehicle.setId(rs.getInt("id"));
                vehicle.setModel(rs.getString("model"));
                vehicle.setBrand(rs.getString("brand"));
                vehicle.setPrice(rs.getFloat("price"));
                data.add(vehicle);
            }
        } catch (SQLException ex) {
            Logger.getLogger(VehicleDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return data;
    }

    public boolean insert(Vehicle vehicle) {
        String sql = "INSERT INTO vehicle (model, brand, price) VALUES (?, ?, ?)";
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, vehicle.getModel());
            ps.setString(2, vehicle.getBrand());
            ps.setFloat(3, vehicle.getPrice());
            ps.execute();
            return true;
        } catch (SQLException ex) {
            Logger.getLogger(VehicleDAO.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
    }

    public boolean update(Vehicle vehicle) {
        String sql = "UPDATE vehicle SET model=?, brand=?, price=? WHERE ID=?";
        try {
            PreparedStatement ps = connection.prepareStatement(sql);

            ps.setString(1, vehicle.getModel());
            ps.setString(2, vehicle.getBrand());
            ps.setFloat(3, vehicle.getPrice());
            ps.setInt(4, vehicle.getId());
            ps.execute();
            return true;
        } catch (SQLException ex) {
            Logger.getLogger(VehicleDAO.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
    }

    public boolean delete(Integer id) {
        String sql = "DELETE FROM vehicle WHERE ID=?";
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, id);
            ps.execute();
            return true;
        } catch (SQLException ex) {
            Logger.getLogger(VehicleDAO.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
    }
}
