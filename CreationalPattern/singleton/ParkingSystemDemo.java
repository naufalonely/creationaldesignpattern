// ParkingSystemDemo.java
public class ParkingSystemDemo {
    public static void main(String[] args) {

        // Mengambil instance DatabaseConnection
        DatabaseConnection db1 = DatabaseConnection.getInstance();
        DatabaseConnection db2 = DatabaseConnection.getInstance();

        db1.connect();

        // Mengambil instance ParkingConfig
        ParkingConfig config1 = ParkingConfig.getInstance();
        ParkingConfig config2 = ParkingConfig.getInstance();

        System.out.println("Tarif per jam: " + config1.getTarifPerJam());
        System.out.println("Jam operasional: " + config1.getJamOperasional());

        // bukti singleton (instance sama)
        System.out.println("DB instance sama? " + (db1 == db2));
        System.out.println("Config instance sama? " + (config1 == config2));

        db1.disconnect();
    }
}
