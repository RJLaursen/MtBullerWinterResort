package src;
import java.io.Serializable;

public class Customer implements Serializable {

    private static final long serialVersionUID = 1L;

    private int id;
    private String name;
    private String skiingLevel;  //Beginner, Intermediate, Expert
    private static int nextID = 101;

    //Null constructor
    public Customer() {
        this.id = 0;
        this.name = "Unknown";
        this.skiingLevel = "Unknown";
    }

    public Customer(String name, String skiingLevel) {
        id = nextID++;
        this.name = name;
        this.skiingLevel = skiingLevel;
    }

    public String getName() {
        return name;
    }
      
    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getSkiingLevel() {
        return skiingLevel;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Skiing Level: " + skiingLevel;
    }
}