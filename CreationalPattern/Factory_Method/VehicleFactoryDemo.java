package Factory_Method;

// VehicleFactoryDemo.java
public class VehicleFactoryDemo {

    public static void main(String[] args) {

        Vehicle kendaraan1 = VehicleFactory.createVehicle("motor", "D 1234 ABC");
        Vehicle kendaraan2 = VehicleFactory.createVehicle("mobil", "B 5678 XYZ");

        kendaraan1.infoKendaraan();
        System.out.println();
        kendaraan2.infoKendaraan();
    }
}
