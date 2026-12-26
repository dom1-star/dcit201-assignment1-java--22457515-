//Dominic Kwabena Afum-Asifu
//22457515
//Q2
public class VehicleTest {

    public static void main(String[] args) {

        Vehicle[] vehicles = {
                new Trotro("GR-1234-24", 15, 10.0, "Madina - Accra"),
                new Taxi("GW-4567-25", 30.0, true),
                new IntercityBus("AS-7890-24", 50, 50.0, "VIP Jeoun"),
                new VipBus("GT-2345-25", 40, 80.0, "STC", true)
        };

        System.out.println("===== TRANSPORT FARE SYSTEM =====");

        for (Vehicle vehicle : vehicles) {

            System.out.println("\n" + vehicle.getDetails());

            double fare = vehicle.calculateFare(20);

            System.out.printf("Fare for 20 km: GHS %.2f%n", fare);
        }
    }
}
