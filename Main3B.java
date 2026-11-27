interface ParkingCharge {
    double calculateCharge();
    void displayDetails();
}

abstract class VehicleParking implements ParkingCharge {
    String vehicleNumber;
    String vehicleType;
    int parkingHours;

    VehicleParking(String number, String type, int hours) {
        vehicleNumber = number;
        vehicleType = type;
        parkingHours = hours;
    }

    public void displayDetails() {
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Parking Hours: " + parkingHours);
        System.out.println("Parking Charge: Rs. " + calculateCharge());
        System.out.println();
    }
}

class TwoWheeler extends VehicleParking {
    TwoWheeler(String number, int hours) {
        super(number, "Two Wheeler", hours);
    }

    public double calculateCharge() {
        if (parkingHours <= 2)
            return parkingHours * 20;
        else
            return 2 * 20 + (parkingHours - 2) * 10;
    }
}

class FourWheeler extends VehicleParking {
    FourWheeler(String number, int hours) {
        super(number, "Four Wheeler", hours);
    }

    public double calculateCharge() {
        if (parkingHours <= 2)
            return parkingHours * 50;
        else
            return 2 * 50 + (parkingHours - 2) * 30;
    }
}

public class Main3B {
    public static void main(String[] args) {
        System.out.println("Name: H.V.Thanmayi");
        System.out.println("USN: 1WN25CS085");

        ParkingCharge vehicle;

        vehicle = new TwoWheeler("KA01AB1234", 4);
        vehicle.displayDetails();

        vehicle = new FourWheeler("KA05CD5678", 3);
        vehicle.displayDetails();
    }
}