//Name: Priscilla Efua Nkrumah
//Student ID: 22475540
//Question 2: Inheritance

// lol, another subclass 
public class IntercityBus extends Vehicle {
    private String company;

public IntercityBus(String registrationNumber, int capacity, double baseFare, String company) {
        super(registrationNumber, capacity, baseFare);
        this.company = company;
}
    public String getCompany() {
    return company;
 }


@Override
    public String getDetails() {
        return super.getDetails() + "|Company: " + company;
    }// not overriding calculateFare here since it uses the same formula as Vehicle class
}