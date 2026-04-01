package jdbc.query;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import jdbc.model.domain.Vehicle;

public class Update {
    public static void update() throws ClassNotFoundException, SQLException {
        Class.forName("org.apache.derby.jdbc.ClientDriver");
        
        String DATABASE_URL = "jdbc:derby://localhost:1527/concessionaria";
        String usuario = "adm";
        String senha = "123";
        
        Connection connection = DriverManager.getConnection(DATABASE_URL, usuario, senha);
        
        String sql = "UPDATE vehicle SET model=?, brand=?, price=? WHERE ID=?";
        PreparedStatement ps = connection.prepareStatement(sql);
        
        Vehicle vehicle = new Vehicle (3, "Speed", "Costelo", (float) 10000.00);
        
        ps.setString(1, vehicle.getModel());
        ps.setString(2, vehicle.getBrand());
        ps.setFloat(3, vehicle.getPrice());
        ps.setInt(4, vehicle.getId());
        ps.execute();
    }
}
