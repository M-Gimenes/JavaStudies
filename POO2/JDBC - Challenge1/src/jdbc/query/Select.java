package jdbc.query;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import jdbc.model.domain.Vehicle;

public class Select {
    public static void select() throws ClassNotFoundException, SQLException {
        Class.forName("org.apache.derby.jdbc.ClientDriver");

        String DATABASE_URL = "jdbc:derby://localhost:1527/concessionaria";
        String usuario = "adm";
        String senha = "123";

        Connection connection = DriverManager.getConnection(DATABASE_URL, usuario, senha);

        String sql = "SELECT * FROM vehicle";
        PreparedStatement ps = connection.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Vehicle vehicle = new Vehicle();
            vehicle.setId(rs.getInt("id"));
            vehicle.setModel(rs.getString("modelo"));
            vehicle.setBrand(rs.getString("marca"));
            vehicle.setPrice(rs.getFloat("preco"));
            System.out.println(vehicle);
        }
    }
}
