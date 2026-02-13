package Factory_Method;

// VehicleFactory.java
public class VehicleFactory {

    public static Vehicle createVehicle(String jenis, String nomorPlat) {

        if (jenis.equalsIgnoreCase("motor")) {
            return new Motor(nomorPlat);
        } else if (jenis.equalsIgnoreCase("mobil")) {
            return new Mobil(nomorPlat);
        } else {
            throw new IllegalArgumentException("Jenis kendaraan tidak dikenali!");
        }
    }
}
