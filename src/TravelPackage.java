package src;
import java.io.Serializable;
import java.time.LocalDate;

public class TravelPackage implements Serializable {

    private static final long serialVersionUID = 1L;

    private int customerId;
    private Accommodation accommodation;
    private LocalDate startDate;
    private int duration;  //In days
    private double liftPassCost;
    private double lessonFee;

    //Null constructor
    public TravelPackage() {
        this.customerId = 0;
        this.accommodation = null;
        this.startDate = LocalDate.now();
        this.duration = 0;
        this.liftPassCost = 0;
        this.lessonFee = 0;
    }

    public TravelPackage(int customerId, LocalDate startDate, int duration) {
        this.customerId = customerId;
        this.startDate = startDate;
        this.duration = duration;
        this.liftPassCost = 0;
        this.lessonFee = 0;
        this.accommodation = null;  //Initialize as null
    }

    //Setter for Accommodation
    public void setAccommodation(Accommodation accommodation) {
        this.accommodation = accommodation;
    }

    //Getter for Accomodation
    public Accommodation getAccommodation() {
        return accommodation;
    }

    //Add lift pass cost to the total package
    public void addLiftPass(double cost) {
        this.liftPassCost += cost;
    }

    //Add lesson fee to the total package
    public void addLessonFee(double fee) {
        this.lessonFee += fee;
    }

    //Calculate the total cost of the package
    public double calculateTotalCost() {
        double accommodationCost = 0;

        if (accommodation != null) {
            accommodationCost = accommodation.getPrice() * duration;
        }

        return accommodationCost + liftPassCost + lessonFee;
    }

    //toString for TravelPackage
    @Override
    public String toString() {
        String accommodationInfo = (accommodation != null) 
            ? "ID: " + accommodation.getId() + ", Type: " + accommodation.getType() + ", Price: $" + accommodation.getPrice()
            : "No accommodation selected";
        
        return "Customer ID: " + customerId +
            ", Accommodation: " + accommodationInfo +
            ", Start Date: " + startDate +
            ", Duration: " + duration + " days,\nLift Pass: $" +
            String.format("%.2f", liftPassCost) +
            ", Lesson Fee: $" +
            String.format("%.2f", lessonFee) +
            ", Total Cost: $" +
            String.format("%.2f", calculateTotalCost());
    }

    //Getter for customer ID
    public int getCustomerId() {
        return customerId;
    }
}