//Name: Priscilla Efua Nkrumah
//Student ID: 22475540
//Question 2: Inheritance

public class VehicleTest {
    public static void main(String[] args) {
     Vehicle[] fleet = new Vehicle[] {
            new Trotro("GR-4567-24", 15, 3.0, "Kasoa to Haatso"),
            new Taxi("ES-5521-21", 5.0, true),
            new IntercityBus("GT-9012-22", 45, 25.0, "STC"),
            new VipBus("GN-7788-23", 55, 35.0, "VIP Jeoun", true)
        };

        double km = 20.0;
        for (int i = 0; i < fleet.length; i++) {
            Vehicle v = fleet[i];
            System.out.println(v.getDetails());
            System.out.printf("20 km fare: GHS %.2f%n%n", v.calculateFare(km));
        }
    }
}