//Name: Priscilla Efua Nkrumah
//Student ID: 22475540
//Question 2: Inheritance
public class Vehicle {
private final String registrationNumber;
// i dont want subclasses to change it, so i made it private final
 private final int capacity;
 protected double baseFare;
 protected static final double RATE_PER_KM = 1.50;

    public Vehicle(String registrationNumber, int capacity, double baseFare) {
        this.registrationNumber = registrationNumber;
        this.capacity = capacity;
        this.baseFare = baseFare;
 }
    public final String getRegistrationNumber() {
        return registrationNumber;
 }
    public int getCapacity() {
        return capacity;
 }
 //following farw formula given in the  question
    public double calculateFare(double km) {
        return baseFare + RATE_PER_KM * km;
}
    public String getDetails() {
        return "Registration: " + registrationNumber + " |Capacity: " + capacity;
    }
}