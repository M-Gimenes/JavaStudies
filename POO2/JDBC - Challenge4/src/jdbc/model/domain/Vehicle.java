package jdbc.model.domain;

public class Vehicle {
    private int id;
    private String model;
    private String brand;
    private float price;
    
    public Vehicle() {}
    
    public Vehicle(int id, String model, String brand, float price) {
        this.id = id;
        this.model = model;
        this.brand = brand;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }    
}
