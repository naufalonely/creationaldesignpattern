// ParkingConfig.java
public class ParkingConfig {
    // static instance
    private static ParkingConfig instance;
    // konfigurasi global
    private double tarifPerJam;
    private String jamOperasional;
    // constructor PRIVATE
    private ParkingConfig() {
        tarifPerJam = 2000;
        jamOperasional = "08.00 - 22.00";
    }
    // akses instance
    public static ParkingConfig getInstance() {
        if (instance == null) {
            instance = new ParkingConfig();
        }
        return instance;
    }
    public double getTarifPerJam() {
        return tarifPerJam;
    }
    public void setTarifPerJam(double tarifPerJam) {
        this.tarifPerJam = tarifPerJam;
    }
    public String getJamOperasional() {
        return jamOperasional;
    }
}
