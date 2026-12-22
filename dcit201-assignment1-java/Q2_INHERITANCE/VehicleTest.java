public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.00, "Madina - Accra"),
            new Taxi("GT-2345-24", 8.00, true),
            new IntercityBus("GC-3456-24", 45, 25.00, "Intercity Express"),
            new VipBus("GV-4567-24", 30, 40.00, "VIP Transport", true)
        };

        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.getDetails());
            System.out.printf("Fare for 20 km: GHS %.2f%n%n", vehicle.calculateFare(20));
        }
    }
}
