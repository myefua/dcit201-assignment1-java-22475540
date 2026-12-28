//Name: Priscilla Efua Nkrumah
//Student ID: 22475540
//Question 2: Inheritance

public class Taxi extends Vehicle {
    private boolean airConditioned;
 public Taxi(String reg, double baseFare, boolean airConditioned) {
        super(reg, 4, baseFare);
        //because taxis are 4 seats and it's fixed
        this.airConditioned = airConditioned;
 }

    @Override
    public double calculateFare(double km) {
        // so we start from usual fare
        double fare = super.calculateFare(km);
        if (airConditioned) {
            //extra 20 perc. for AC
            fare = fare * 1.20;
        }
        return fare;
    }
    @Override
    public String getDetails() {
        String acStatus = airConditioned ? "A/C: It's a yes" : "A/C: No";
        return super.getDetails() + "|" + acStatus;
    }
}