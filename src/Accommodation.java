package src;
import java.io.Serializable;

public class Accommodation implements Serializable {

    private static final long serialVersionUID = 1L;
    
    private int id;
    private String type;
    private double price;
    private boolean isAvailable;

    //Null constructor
    public Accommodation() {
        this.id = 0;
        this.type = "Unknown";
        this.price = 0.0;
        this.isAvailable = true;
    }

    public Accommodation(int id, String type, double price) {
        this.id = id;
        this.type = type;
        this.price = price;
        this.isAvailable = true;
    }

    public int getId() {
        return id;
    }

    public String getType() {
        return type;
    }

    public double getPrice() {
        return price;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
    }

    @Override
    public String toString() {
        return "ID: " + id +
            ", Type: " + type +
            ", Price: $" + String.format("%.2f", price) +
            ", Available: " + isAvailable;
    }
}