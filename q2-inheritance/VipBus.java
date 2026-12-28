//Name: Priscilla Efua Nkrumah
//Student ID: 22475540
//Question 2: Inheritance

public class VipBus extends IntercityBus {
    private boolean hasWifi;

 public VipBus(String registrationNumber, int capacity, double baseFare, String company, boolean hasWifi) {
        super(registrationNumber, capacity, baseFare, company);
        //another superclass constructor call, this time to intercitybus
        this.hasWifi = hasWifi;
}


    @Override
    public double calculateFare(double km) {
        //vip has 1.5x intercity bus fare
        return super.calculateFare(km) * 1.5;
    }
    @Override
    public String getDetails() {
        String wifiStatus = hasWifi ? "Wi-Fi: It's a yes" : "Wi-Fi: No";
        return super.getDetails() + "|" + wifiStatus;
    }
}