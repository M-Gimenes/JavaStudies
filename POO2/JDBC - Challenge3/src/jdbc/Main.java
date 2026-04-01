package jdbc;

import jdbc.model.dao.VehicleDAO;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;
import jdbc.model.domain.Vehicle;

public class Main {

    public static void main(String[] args) throws ClassNotFoundException, SQLException {
        VehicleDAO vehicleDAO = new VehicleDAO();
        Boolean output;
        Scanner scanner = new Scanner(System.in);

        System.out.println("1 - Get All\n"
                + "2 - Insert\n"
                + "3 - Update\n"
                + "4 - Delete");

        System.out.print("Digite um número: ");
        int num = scanner.nextInt();

        switch (num) {
            case 1:
                List<Vehicle> list = vehicleDAO.getAll();
                list.forEach((vehicle) -> {
                    System.out.println(vehicle);
                });
                break;
            case 2:
                output = vehicleDAO.insert(new Vehicle(5, "Fusca", "Volkswagen", (float) 20000.00));
                System.out.println(output);
                break;
            case 3:
                output = vehicleDAO.update(new Vehicle(1, "Focus", "Ford", (float) 300000.00));
                System.out.println(output);
                break;
            case 4:
                output = vehicleDAO.delete(1);
                System.out.println(output);
                break;
            default:
                System.out.println("Number out of range.");
        }
        scanner.close();
    }
}
