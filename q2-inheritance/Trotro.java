//Name: Priscilla Efua Nkrumah
//Student ID: 22475540
//Question 2: Inheritance

public class Trotro extends Vehicle {
    //first subclass of Vehicle class
    private String route;
    public Trotro(String registrationNumber, int capacity, double baseFare, String route) {
        super(registrationNumber, capacity, baseFare);
        // calling superclass Vehicle's constructor first
        this.route = route;
}
//nb trotros use 0.80 perkm, not 1.50 like the others

    @Override
    public double calculateFare(double km) {
        return baseFare + 0.80 * km;
 }
    @Override
    public String getDetails() {
        return super.getDetails() + "|Here is the route: " + route;
    }
}